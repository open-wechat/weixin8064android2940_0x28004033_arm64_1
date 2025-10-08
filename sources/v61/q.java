package v61;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ h0 f379258d;

    /* renamed from: e */
    public final /* synthetic */ boolean f379259e;

    /* renamed from: f */
    public final /* synthetic */ f0 f379260f;

    /* renamed from: g */
    public final /* synthetic */ f0 f379261g;

    /* renamed from: h */
    public final /* synthetic */ f0 f379262h;

    /* renamed from: i */
    public final /* synthetic */ f0 f379263i;

    /* renamed from: m */
    public final /* synthetic */ int f379264m;

    /* renamed from: n */
    public final /* synthetic */ AppBrandRuntime f379265n;

    /* renamed from: o */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f379266o;

    /* renamed from: p */
    public final /* synthetic */ int f379267p;

    /* renamed from: q */
    public final /* synthetic */ s f379268q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(h0 h0Var, boolean z16, f0 f0Var, f0 f0Var2, f0 f0Var3, f0 f0Var4, int i16, AppBrandRuntime appBrandRuntime, com.tencent.mm.plugin.appbrand.y yVar, int i17, s sVar, Continuation continuation) {
        super(2, continuation);
        this.f379258d = h0Var;
        this.f379259e = z16;
        this.f379260f = f0Var;
        this.f379261g = f0Var2;
        this.f379262h = f0Var3;
        this.f379263i = f0Var4;
        this.f379264m = i16;
        this.f379265n = appBrandRuntime;
        this.f379266o = yVar;
        this.f379267p = i17;
        this.f379268q = sVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f379258d, this.f379259e, this.f379260f, this.f379261g, this.f379262h, this.f379263i, this.f379264m, this.f379265n, this.f379266o, this.f379267p, this.f379268q, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        q qVar = (q) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        qVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        float fMin;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            if (v9.f182561c) {
                boolean zZ0 = com.tencent.mm.sdk.platformtools.x.z0((Bitmap) this.f379258d.f292782d, 100, Bitmap.CompressFormat.JPEG, vj0.b.D() + "AppSnapshot.jpg", false);
                StringBuilder sb6 = new StringBuilder("test bitmap path: ");
                sb6.append(vj0.b.D());
                sb6.append("AppSnapshot.jpg, isOk:");
                sb6.append(zZ0);
                m2.j("MicroMsg.AppBrand.JsApiSetAppSnapshotStrategy", sb6.toString(), null);
            }
            if (this.f379259e) {
                int i16 = this.f379260f.f292775d + this.f379261g.f292775d;
                Object obj2 = this.f379258d.f292782d;
                kotlin.jvm.internal.o.d(obj2);
                if (i16 > ((Bitmap) obj2).getWidth()) {
                    StringBuilder sb7 = new StringBuilder("clip fail, x + width:");
                    sb7.append(this.f379260f.f292775d + this.f379261g.f292775d);
                    sb7.append(" snapshot!!.width:");
                    Object obj3 = this.f379258d.f292782d;
                    kotlin.jvm.internal.o.d(obj3);
                    sb7.append(((Bitmap) obj3).getWidth());
                    m2.s("MicroMsg.AppBrand.JsApiSetAppSnapshotStrategy", sb7.toString(), null);
                    f0 f0Var = this.f379261g;
                    Object obj4 = this.f379258d.f292782d;
                    kotlin.jvm.internal.o.d(obj4);
                    f0Var.f292775d = ((Bitmap) obj4).getWidth() - this.f379260f.f292775d;
                }
                int i17 = this.f379262h.f292775d + this.f379263i.f292775d;
                Object obj5 = this.f379258d.f292782d;
                kotlin.jvm.internal.o.d(obj5);
                if (i17 > ((Bitmap) obj5).getHeight()) {
                    StringBuilder sb8 = new StringBuilder("clip fail, y + height:");
                    sb8.append(this.f379262h.f292775d + this.f379263i.f292775d);
                    sb8.append(" height:");
                    Object obj6 = this.f379258d.f292782d;
                    kotlin.jvm.internal.o.d(obj6);
                    sb8.append(((Bitmap) obj6).getHeight());
                    m2.s("MicroMsg.AppBrand.JsApiSetAppSnapshotStrategy", sb8.toString(), null);
                    f0 f0Var2 = this.f379263i;
                    Object obj7 = this.f379258d.f292782d;
                    kotlin.jvm.internal.o.d(obj7);
                    f0Var2.f292775d = ((Bitmap) obj7).getHeight() - this.f379262h.f292775d;
                }
                h0 h0Var = this.f379258d;
                Object obj8 = h0Var.f292782d;
                kotlin.jvm.internal.o.d(obj8);
                int i18 = this.f379260f.f292775d;
                int i19 = this.f379262h.f292775d;
                int i26 = this.f379261g.f292775d;
                int i27 = this.f379263i.f292775d;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i27));
                arrayList.add(Integer.valueOf(i26));
                arrayList.add(Integer.valueOf(i19));
                arrayList.add(Integer.valueOf(i18));
                arrayList.add((Bitmap) obj8);
                Object obj9 = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj9, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/security/JsApiSetAppSnapshotStrategy$invoke$1$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
                ie0.a.e(obj9, bitmapCreateBitmap, "com/tencent/mm/plugin/appbrand/jsapi/security/JsApiSetAppSnapshotStrategy$invoke$1$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                h0Var.f292782d = bitmapCreateBitmap;
            }
            if (v9.f182561c) {
                boolean zZ02 = com.tencent.mm.sdk.platformtools.x.z0((Bitmap) this.f379258d.f292782d, 100, Bitmap.CompressFormat.JPEG, vj0.b.D() + "AppSnapshot_After.jpg", false);
                StringBuilder sb9 = new StringBuilder("test bitmap path: ");
                sb9.append(vj0.b.D());
                sb9.append("AppSnapshot_After.jpg, isOk:");
                sb9.append(zZ02);
                m2.j("MicroMsg.AppBrand.JsApiSetAppSnapshotStrategy", sb9.toString(), null);
            }
            int i28 = this.f379264m;
            if (i28 > 0) {
                float f16 = i28;
                Object obj10 = this.f379258d.f292782d;
                kotlin.jvm.internal.o.d(obj10);
                int width = ((Bitmap) obj10).getWidth();
                kotlin.jvm.internal.o.d(this.f379258d.f292782d);
                fMin = f16 / Math.min(width, ((Bitmap) r10).getHeight());
            } else {
                fMin = 1.0f;
            }
            d dVar = e.f379236i;
            if (fMin >= 1.0f) {
                Object obj11 = this.f379258d.f292782d;
                kotlin.jvm.internal.o.d(obj11);
                t8 t8VarG0 = this.f379265n.g0();
                kotlin.jvm.internal.o.f(t8VarG0, "getService(...)");
                dVar.a((Bitmap) obj11, t8VarG0, false);
            } else {
                Bitmap bitmapB0 = com.tencent.mm.sdk.platformtools.x.B0((Bitmap) this.f379258d.f292782d, fMin, fMin, true);
                if (v9.f182561c) {
                    boolean zZ03 = com.tencent.mm.sdk.platformtools.x.z0(bitmapB0, 100, Bitmap.CompressFormat.JPEG, vj0.b.D() + "AppSnapshot_After_Scale.jpg", false);
                    StringBuilder sb10 = new StringBuilder("test bitmap path: ");
                    sb10.append(vj0.b.D());
                    sb10.append("AppSnapshot_After.jpg, isOk:");
                    sb10.append(zZ03);
                    m2.j("MicroMsg.AppBrand.JsApiSetAppSnapshotStrategy", sb10.toString(), null);
                }
                if (bitmapB0 != null && !bitmapB0.isRecycled()) {
                    t8 t8VarG02 = this.f379265n.g0();
                    kotlin.jvm.internal.o.f(t8VarG02, "getService(...)");
                    dVar.a(bitmapB0, t8VarG02, true);
                }
            }
            com.tencent.mm.plugin.appbrand.y yVar = this.f379266o;
            int i29 = this.f379267p;
            s sVar = this.f379268q;
            sVar.getClass();
            String str = TextUtils.isEmpty(null) ? "ok" : null;
            String str2 = str == null ? "" : str;
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 0);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            yVar.a(i29, sVar.u(str2, jSONObject));
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrand.JsApiSetAppSnapshotStrategy", "scale and dispatch bitmap for " + this.f379265n.f70470m + ", get exception:" + e17, null);
            com.tencent.mm.plugin.appbrand.y yVar2 = this.f379266o;
            int i36 = this.f379267p;
            s sVar2 = this.f379268q;
            sVar2.getClass();
            String str4 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            String str5 = str4 != null ? str4 : "";
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            yVar2.a(i36, sVar2.u(str5, jSONObject2));
        }
        return oh5.f0.f319900a;
    }
}
