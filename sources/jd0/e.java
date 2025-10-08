package jd0;

import android.util.Base64;
import bv4.n0;
import com.tencent.mm.flutter.plugin.proto.p0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import e64.g0;
import e64.j0;
import e64.o0;
import e64.o1;
import gd0.j;
import h64.a1;
import ia0.h1;
import ia0.v0;
import ja0.e0;
import ja0.h0;
import ja0.i0;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes9.dex */
public final class e extends l implements p {

    /* renamed from: d */
    public final /* synthetic */ String f279322d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, Continuation continuation) {
        super(2, continuation);
        this.f279322d = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f279322d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.flutter.plugin.proto.f fVar = new com.tencent.mm.flutter.plugin.proto.f();
        String str = this.f279322d;
        if (fd0.a.a(str)) {
            m2.j("MicroMsg.TextStatusDataSource", "do not show text status cause in black list!", null);
            return fVar;
        }
        ((h1) ((h0) n0.c(h0.class))).getClass();
        b64.f fVarM = r44.f0.f341985a.M(str);
        if (fVarM == null) {
            return fVar;
        }
        p0 p0Var = new p0();
        p0Var.f64067d = fVarM.field_StatusID;
        p0Var.f64076p = fVarM.field_PoiName;
        a aVar2 = b.f279310d;
        int i16 = fVarM.field_MediaType;
        aVar2.getClass();
        boolean z16 = true;
        p0Var.f64069f = (i16 != 1 ? i16 != 2 ? b.f279311e : b.f279313g : b.f279312f).ordinal();
        p0Var.f64074n = fVarM.field_MediaUrl;
        p0Var.f64075o = fVarM.field_MediaThumbUrl;
        p0Var.f64068e = fVarM.field_CreateTime * 1000;
        p0Var.f64073m = fVarM.field_Description;
        String str2 = fVarM.field_IconID;
        ((v0) ((e0) n0.c(e0.class))).getClass();
        p64.f0 f0Var = p64.f0.f325331a;
        o1 o1VarJ = f0Var.j(str2);
        ((v0) ((e0) n0.c(e0.class))).getClass();
        g0 g0VarG = o1VarJ != null ? p64.g0.g(o1VarJ) : null;
        if (g0VarG == null) {
            e0 e0Var = (e0) n0.c(e0.class);
            LinkedList linkedList = i0.x(fVarM, false, 1, null).f219269m;
            ((v0) e0Var).getClass();
            g0VarG = linkedList != null ? p64.g0.h(linkedList) : null;
        }
        o0 o0VarX = i0.x(fVarM, false, 1, null);
        p0Var.f64082v = "0";
        String strD = n54.a.d(o0VarX);
        if (strD != null && !wk5.n0.K(strD)) {
            z16 = false;
        }
        if (!z16) {
            h0 h0Var = (h0) n0.c(h0.class);
            LinkedList linkedList2 = o0VarX.f219266g;
            ((h1) h0Var).getClass();
            j0 j0VarA = linkedList2 != null ? a1.a(linkedList2) : null;
            if (j0VarA != null && o.b(j0VarA.f219189d, "5")) {
                byte[] bArrDecode = Base64.decode(j0VarA.f219191f, 0);
                FinderObject finderObject = new FinderObject();
                finderObject.parseFrom(bArrDecode);
                p0Var.f64078r = j.a(finderObject);
            }
            LinkedList jumpInfos = o0VarX.f219266g;
            o.f(jumpInfos, "jumpInfos");
            j0 j0Var = (j0) ph5.n0.X(jumpInfos);
            if (j0Var != null) {
                p0Var.f64082v = j0Var.f219189d;
            }
        }
        p0Var.f64080t = n54.a.c(o0VarX);
        p0Var.f64081u = n54.a.e(o0VarX);
        ((v0) ((e0) n0.c(e0.class))).getClass();
        p0Var.f64071h = f0Var.m(o0VarX);
        p0Var.f64070g = g0VarG != null ? g0VarG.f219089d : null;
        p0Var.f64072i = o0VarX.f219264e;
        p0Var.f64079s = fVarM.J0();
        p0Var.f64077q = fVarM.field_backgroundId;
        if (!o.b(p0Var.f64082v, "0")) {
            p0Var.f64069f = 0;
            p0Var.f64077q = "text_state_default_image_2";
        }
        fVar.f63978d = p0Var;
        return fVar;
    }
}
