package pa4;

import bv4.n0;
import com.tencent.mm.plugin.updater.xlabupdater.DialogDownloadUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes9.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f326174d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DialogDownloadUI f326175e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(DialogDownloadUI dialogDownloadUI, Continuation continuation) {
        super(2, continuation);
        this.f326175e = dialogDownloadUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f326175e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IOException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f326174d;
        DialogDownloadUI dialogDownloadUI = this.f326175e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c0 c0Var = c0.f326176a;
            String cdnUrl = dialogDownloadUI.M6().f396253p;
            kotlin.jvm.internal.o.f(cdnUrl, "cdnUrl");
            String strG = c0Var.g(cdnUrl);
            this.f326174d = 1;
            obj = ((wv.f) ((xv.x) n0.c(xv.x.class))).ga(strG, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m2.j("MicroMsg.XUpdate.DialogDownloadUI", "isCdnDownloading: " + zBooleanValue, null);
        int i17 = DialogDownloadUI.f165437h;
        dialogDownloadUI.getClass();
        if (zBooleanValue) {
            c0 c0Var2 = c0.f326176a;
            String cdnUrl2 = dialogDownloadUI.M6().f396253p;
            kotlin.jvm.internal.o.f(cdnUrl2, "cdnUrl");
            if (c0Var2.e(cdnUrl2) != 1) {
                String cdnUrl3 = dialogDownloadUI.M6().f396253p;
                kotlin.jvm.internal.o.f(cdnUrl3, "cdnUrl");
                c0Var2.i(cdnUrl3, 1);
            }
        }
        if (!zBooleanValue) {
            c0 c0Var3 = c0.f326176a;
            String cdnUrl4 = dialogDownloadUI.M6().f396253p;
            kotlin.jvm.internal.o.f(cdnUrl4, "cdnUrl");
            if (c0Var3.e(cdnUrl4) == 1) {
                String cdnUrl5 = dialogDownloadUI.M6().f396253p;
                kotlin.jvm.internal.o.f(cdnUrl5, "cdnUrl");
                c0Var3.i(cdnUrl5, 0);
            }
        }
        if (!zBooleanValue) {
            c0 c0Var4 = c0.f326176a;
            String cdnUrl6 = dialogDownloadUI.M6().f396253p;
            kotlin.jvm.internal.o.f(cdnUrl6, "cdnUrl");
            if (dialogDownloadUI.L6(c0Var4.f(cdnUrl6))) {
                String cdnUrl7 = dialogDownloadUI.M6().f396253p;
                kotlin.jvm.internal.o.f(cdnUrl7, "cdnUrl");
                c0Var4.i(cdnUrl7, 2);
            }
        }
        if (!zBooleanValue) {
            c0 c0Var5 = c0.f326176a;
            String cdnUrl8 = dialogDownloadUI.M6().f396253p;
            kotlin.jvm.internal.o.f(cdnUrl8, "cdnUrl");
            if (!dialogDownloadUI.L6(c0Var5.f(cdnUrl8))) {
                String cdnUrl9 = dialogDownloadUI.M6().f396253p;
                kotlin.jvm.internal.o.f(cdnUrl9, "cdnUrl");
                c0Var5.i(cdnUrl9, 0);
            }
        }
        dialogDownloadUI.Q6();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!zBooleanValue) {
            c0 c0Var6 = c0.f326176a;
            String cdnUrl10 = dialogDownloadUI.M6().f396253p;
            kotlin.jvm.internal.o.f(cdnUrl10, "cdnUrl");
            if (c0Var6.e(cdnUrl10) == 2) {
                String cdnUrl11 = dialogDownloadUI.M6().f396253p;
                kotlin.jvm.internal.o.f(cdnUrl11, "cdnUrl");
                if (dialogDownloadUI.L6(c0Var6.f(cdnUrl11))) {
                    dialogDownloadUI.P6(dialogDownloadUI.M6());
                    m2.j("MicroMsg.XUpdate.DialogDownloadUI", "startDownload but has been success", null);
                    return f0Var;
                }
            }
        }
        if (zBooleanValue) {
            dialogDownloadUI.S6();
        }
        return f0Var;
    }
}
