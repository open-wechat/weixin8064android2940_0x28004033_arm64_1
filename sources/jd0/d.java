package jd0;

import android.graphics.Bitmap;
import bv4.n0;
import c30.i;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.vfs.w6;
import d30.m0;
import di5.p;
import ia0.h1;
import ia0.t0;
import ja0.d0;
import ja0.h0;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import p64.n;
import vh5.l;

/* loaded from: classes7.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f279316d;

    /* renamed from: e, reason: collision with root package name */
    public Object f279317e;

    /* renamed from: f, reason: collision with root package name */
    public int f279318f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f279319g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f279320h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f279321i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, String str2, String str3, Continuation continuation) {
        super(2, continuation);
        this.f279319g = str;
        this.f279320h = str2;
        this.f279321i = str3;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f279319g, this.f279320h, this.f279321i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String path;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f279318f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            d0 d0Var = (d0) n0.c(d0.class);
            String statusId = this.f279319g;
            String url = this.f279320h;
            ((t0) d0Var).getClass();
            o.g(statusId, "statusId");
            o.g(url, "url");
            String strG = n.f325388a.g("image", statusId, url);
            o.d(strG);
            if (w6.k(strG)) {
                m2.j("MicroMsg.TextStatusDataSource", "getImageFile: file is ready: ".concat(strG), null);
                return strG;
            }
            m2.j("MicroMsg.TextStatusDataSource", "start downloading image: " + this.f279320h + ", path=" + strG, null);
            String str = this.f279320h;
            this.f279316d = strG;
            this.f279317e = str;
            this.f279318f = 1;
            th5.n nVar = new th5.n(uh5.f.b(this));
            ((i) ((m0) n0.c(m0.class))).sa(str, new c(nVar));
            Object objA = nVar.a();
            if (objA == aVar) {
                return aVar;
            }
            path = strG;
            obj = objA;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            path = (String) this.f279316d;
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap == null) {
            m2.s("MicroMsg.TextStatusDataSource", "failed to download bitmap, url=" + this.f279320h + ", path=" + path, null);
            return null;
        }
        h0 h0Var = (h0) n0.c(h0.class);
        String str2 = this.f279321i;
        ((h1) h0Var).getClass();
        b64.f fVarC = r44.f0.f341985a.H().c(str2);
        if (fVarC == null) {
            m2.s("MicroMsg.TextStatusDataSource", "no text status found for " + this.f279321i, null);
            return null;
        }
        if (!o.b(this.f279319g, fVarC.field_StatusID)) {
            m2.j("MicroMsg.TextStatusDataSource", "status changed, discard this request, expected status id is " + this.f279319g + ", latest one is " + fVarC.field_StatusID, null);
            return path;
        }
        synchronized (f.class) {
            if (w6.k(path)) {
                m2.s("MicroMsg.TextStatusDataSource", "File has been created by another task, so we can reuse it", null);
                return path;
            }
            o.g(path, "path");
            try {
                x.z0(bitmap, 100, Bitmap.CompressFormat.PNG, path, false);
            } catch (IOException e16) {
                m2.e("MicroMsg.TextStatusDataSource", "save bitmap to image failed: " + e16, null);
            }
            m2.j("MicroMsg.TextStatusDataSource", "bitmap has been exported to ".concat(path), null);
            return path;
        }
    }
}
