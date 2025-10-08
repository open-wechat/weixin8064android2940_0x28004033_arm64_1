package gv;

import com.google.protobuf.t9;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class o0 implements j23.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f256315a;

    public o0(v0 v0Var) {
        this.f256315a = v0Var;
    }

    @Override // j23.i
    public void a(Object obj, j23.g callback) {
        ak0.d view = (ak0.d) obj;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (f(view)) {
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            h0Var.f292782d = "";
            com.tencent.mm.flutter.plugin.proto.l builder = com.tencent.mm.flutter.plugin.proto.m.f64044g.toBuilder();
            Object obj2 = view.f4079a;
            if (obj2 instanceof com.tencent.mm.flutter.plugin.proto.i) {
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.flutter.plugin.proto.MagicSclBizApi.MBApiInsertFrameSet.Builder");
                int i16 = ((com.tencent.mm.flutter.plugin.proto.i) obj2).f63992e;
                builder.f64022d |= 1;
                builder.f64023e = i16;
                builder.onChanged();
                h0Var.f292782d = "removeFrameSet";
            }
            this.f256315a.f256342x.g((String) h0Var.f292782d, builder.build().toByteArray(), new l0(callback, this, h0Var));
        }
    }

    @Override // j23.i
    public Object b(JSONObject data) {
        kotlin.jvm.internal.o.g(data, "data");
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("position");
        return new i0(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("left", -1) : -1, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("top", -1) : -1, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("width", -1) : -1, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("height", -1) : -1, data.optInt("hide"));
    }

    @Override // j23.i
    public j23.h c(Object obj) {
        ak0.d view = (ak0.d) obj;
        kotlin.jvm.internal.o.g(view, "view");
        return new n0();
    }

    @Override // j23.i
    public void d(Object obj, Object obj2, j23.g callback) {
        ak0.d view = (ak0.d) obj;
        i0 viewAttribute = (i0) obj2;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(viewAttribute, "viewAttribute");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (f(view)) {
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            h0Var.f292782d = "";
            com.tencent.mm.flutter.plugin.proto.g0 builder = com.tencent.mm.flutter.plugin.proto.h0.f63984i.toBuilder();
            Object obj3 = view.f4079a;
            if (obj3 instanceof com.tencent.mm.flutter.plugin.proto.i) {
                kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type com.tencent.mm.flutter.plugin.proto.MagicSclBizApi.MBApiInsertFrameSet.Builder");
                int i16 = ((com.tencent.mm.flutter.plugin.proto.i) obj3).f63992e;
                builder.f63979d |= 1;
                builder.f63980e = i16;
                builder.onChanged();
                com.tencent.mm.flutter.plugin.proto.j0 j0VarI = com.tencent.mm.flutter.plugin.proto.k0.i();
                j0VarI.h(rh5.b.c(viewAttribute.f256278a, new int[0]));
                j0VarI.i(rh5.b.c(viewAttribute.f256279b, new int[0]));
                j0VarI.j(rh5.b.c(viewAttribute.f256280c, new int[0]));
                j0VarI.g(rh5.b.c(viewAttribute.f256281d, new int[0]));
                com.tencent.mm.flutter.plugin.proto.k0 k0VarBuild = j0VarI.build();
                t9 t9Var = builder.f63983h;
                if (t9Var == null) {
                    builder.f63982g = k0VarBuild;
                    builder.onChanged();
                } else {
                    t9Var.i(k0VarBuild);
                }
                int i17 = builder.f63979d | 4;
                builder.f63979d = i17;
                boolean z16 = viewAttribute.f256282e > 0;
                builder.f63979d = i17 | 2;
                builder.f63981f = z16;
                builder.onChanged();
                m2.j("MicroMsg.MagicBrandBaseBiz", ((String) h0Var.f292782d) + " viewId:" + builder.f63980e + ",left:" + j0VarI.f64010e + "top:" + j0VarI.f64011f + "height:" + j0VarI.f64013h + "width:" + j0VarI.f64012g, null);
                h0Var.f292782d = "updateFrameSet";
            } else {
                m2.e("MicroMsg.MagicBrandBaseBiz", "view.message is not a MagicSclBizApi.MBApiInsertFrameSet.Builder", null);
            }
            this.f256315a.f256342x.g((String) h0Var.f292782d, builder.build().toByteArray(), new m0(callback, this, h0Var));
        }
    }

    @Override // j23.i
    public void e(Object obj, Object obj2, j23.g callback) {
        ak0.d view = (ak0.d) obj;
        i0 viewAttribute = (i0) obj2;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(viewAttribute, "viewAttribute");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (f(view)) {
            v0 v0Var = this.f256315a;
            view.f4080b = new WeakReference(v0Var.f256342x);
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            h0Var.f292782d = "";
            Object obj3 = view.f4079a;
            if (!(obj3 instanceof com.tencent.mm.flutter.plugin.proto.i)) {
                m2.e("MicroMsg.MagicBrandBaseBiz", "apiName invalid", null);
                return;
            }
            com.tencent.mm.flutter.plugin.proto.j0 j0VarI = com.tencent.mm.flutter.plugin.proto.k0.i();
            j0VarI.h(viewAttribute.f256278a);
            j0VarI.i(viewAttribute.f256279b);
            j0VarI.j(viewAttribute.f256280c);
            j0VarI.g(viewAttribute.f256281d);
            kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type com.tencent.mm.flutter.plugin.proto.MagicSclBizApi.MBApiInsertFrameSet.Builder");
            com.tencent.mm.flutter.plugin.proto.i iVar = (com.tencent.mm.flutter.plugin.proto.i) obj3;
            com.tencent.mm.flutter.plugin.proto.k0 k0VarBuild = j0VarI.build();
            t9 t9Var = iVar.f63996i;
            if (t9Var == null) {
                iVar.f63995h = k0VarBuild;
                iVar.onChanged();
            } else {
                t9Var.i(k0VarBuild);
            }
            int i16 = iVar.f63991d | 8;
            iVar.f63991d = i16;
            boolean z16 = viewAttribute.f256282e > 0;
            iVar.f63991d = i16 | 16;
            iVar.f63997m = z16;
            iVar.onChanged();
            com.tencent.mm.flutter.plugin.proto.j jVarC = iVar.build();
            h0Var.f292782d = "insertFrameSet";
            m2.j("MicroMsg.MagicBrandBaseBiz", ((String) h0Var.f292782d) + " viewId:" + iVar.f63992e + ",left:" + iVar.e().f64017e + "top:" + iVar.e().f64018f + "height:" + iVar.e().f64020h + "width:" + iVar.e().f64019g, null);
            v0Var.f256342x.g((String) h0Var.f292782d, jVarC.toByteArray(), new k0(callback, this, h0Var));
        }
    }

    public final boolean f(ak0.d view) {
        String strS;
        kotlin.jvm.internal.o.g(view, "view");
        Object obj = view.f4079a;
        if (!(obj instanceof com.tencent.mm.flutter.plugin.proto.i)) {
            m2.j("MicroMsg.MagicBrandBaseBiz", "is not MBApiInsertFrameSet,no need to transfer flutter", null);
            return false;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.flutter.plugin.proto.MagicSclBizApi.MBApiInsertFrameSet.Builder");
        com.tencent.mm.flutter.plugin.proto.i iVar = (com.tencent.mm.flutter.plugin.proto.i) obj;
        Object obj2 = iVar.f63994g;
        if (obj2 instanceof String) {
            strS = (String) obj2;
        } else {
            com.google.protobuf.y yVar = (com.google.protobuf.y) obj2;
            strS = yVar.s();
            if (yVar.m()) {
                iVar.f63994g = strS;
            }
        }
        return kotlin.jvm.internal.o.b(strS, "popup");
    }

    public final l23.z g(int i16, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        if (i16 == 0) {
            return l23.x.f295367a;
        }
        return new l23.z(4, "fail:internal errorflutterErrCode: " + i16 + ", flutterErrCode:" + errMsg);
    }
}
