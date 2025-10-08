package y62;

import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.ui.MMActivity;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;
import wq4.hp1;
import wq4.qt1;

/* loaded from: classes.dex */
public final class e1 extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public long f430504m;

    /* renamed from: n, reason: collision with root package name */
    public qp2.j f430505n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f430506o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.assist.y1 f430507p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public static final void N3(e1 e1Var) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = e1Var.f430506o;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        e1Var.f430506o = com.tencent.mm.ui.widget.dialog.r3.g(e1Var.B3(), e1Var.B3().getString(R.string.f46576zq), true, 3, new d1(e1Var));
    }

    public final Object O3(hp1 hp1Var, boolean z16, int i16, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element", 6);
        jSONObject.put("type", 1);
        jSONObject.put("sub_element", 7);
        jSONObject.put("sub_type", 3);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.L6((pp2.qa) mVarC, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
        us4.n nVar = new us4.n(rVar);
        rb2.f1 f1Var = new rb2.f1(((zd2.x0) business(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) business(zd2.x0.class)).f444313m, i16, rb2.f1.f343955u.d(hp1Var));
        ma5.g gVarJ = f1Var.j();
        gVarJ.K(new v0(nVar, this, z16));
        gVarJ.m((MMActivity) B3());
        this.f430505n = f1Var;
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object P3(java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof y62.x0
            if (r0 == 0) goto L13
            r0 = r8
            y62.x0 r0 = (y62.x0) r0
            int r1 = r0.f432112g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f432112g = r1
            goto L18
        L13:
            y62.x0 r0 = new y62.x0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f432110e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f432112g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r7 = r0.f432109d
            java.lang.String r7 = (java.lang.String) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L43
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            kotlin.ResultKt.throwOnFailure(r8)
            md2.j0 r8 = md2.j0.f304071a
            r0.f432109d = r7
            r0.f432112g = r3
            java.lang.Object r8 = r8.a(r7, r0)
            if (r8 != r1) goto L43
            return r1
        L43:
            java.lang.String r8 = (java.lang.String) r8
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "#prepareExecuteUploadForFile imageLocalPath="
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r1 = " url="
            r0.append(r1)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "FinderLiveEditCoverController"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            r0 = 0
            if (r8 == 0) goto L6d
            int r1 = r8.length()
            if (r1 != 0) goto L6b
            goto L6d
        L6b:
            r1 = r0
            goto L6e
        L6d:
            r1 = r3
        L6e:
            if (r1 == 0) goto L71
            return r2
        L71:
            wq4.hp1 r1 = new wq4.hp1
            r1.<init>()
            r1.set(r0, r8)
            long r4 = com.tencent.mm.vfs.w6.l(r7)
            int r8 = (int) r4
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r4 = 2
            r1.set(r4, r8)
            if (r7 == 0) goto L8e
            int r8 = r7.length()
            if (r8 != 0) goto L8f
        L8e:
            r0 = r3
        L8f:
            if (r0 == 0) goto L92
            goto Lac
        L92:
            boolean r8 = com.tencent.mm.vfs.w6.k(r7)
            if (r8 != 0) goto L99
            goto Lac
        L99:
            android.graphics.BitmapFactory$Options r8 = new android.graphics.BitmapFactory$Options
            r8.<init>()
            r8.inJustDecodeBounds = r3
            com.tencent.mm.graphics.e.d(r7, r8)
            android.graphics.Point r2 = new android.graphics.Point
            int r7 = r8.outWidth
            int r8 = r8.outHeight
            r2.<init>(r7, r8)
        Lac:
            r7 = 0
            if (r2 == 0) goto Lb3
            int r8 = r2.x
            float r8 = (float) r8
            goto Lb4
        Lb3:
            r8 = r7
        Lb4:
            r0 = 3
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            r1.set(r0, r8)
            if (r2 == 0) goto Lc1
            int r7 = r2.y
            float r7 = (float) r7
        Lc1:
            r8 = 4
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            r1.set(r8, r7)
            r7 = 5
            java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
            r1.set(r7, r8)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.e1.P3(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void Q3() {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(B3(), 1, true);
        Resources resources = B3().getResources();
        Object[] objArr = new Object[2];
        qt1 qt1Var = ((zd2.y0) business(zd2.y0.class)).f444345f;
        objArr[0] = Integer.valueOf(qt1Var != null ? qt1Var.getInteger(1) : 0);
        qt1 qt1Var2 = ((zd2.y0) business(zd2.y0.class)).f444345f;
        objArr[1] = Integer.valueOf(qt1Var2 != null ? qt1Var2.getInteger(0) : 0);
        i1Var.q(resources.getString(R.string.e66, objArr), 17, 0);
        i1Var.f198461i = new z0(this);
        i1Var.f198469q = new b1(this);
        i1Var.u();
    }

    public final void R3() {
        qt1 qt1Var = ((zd2.y0) business(zd2.y0.class)).f444345f;
        if ((qt1Var != null ? qt1Var.getInteger(0) : 0) <= 0) {
            tw4.u7.g(A3(), B3().getResources().getString(R.string.e67));
            return;
        }
        if (nt0.kc.c() - this.f430504m < 60000) {
            tw4.u7.g(A3(), B3().getResources().getString(R.string.e68));
        } else if (I3()) {
            K3(new c1(this));
        } else {
            Q3();
        }
    }

    @Override // d72.e
    public void onActivityResult(int i16, int i17, Intent intent) {
        Uri data;
        String strB = null;
        if (i16 == 100115) {
            if (i17 != -1) {
                com.tencent.mm.plugin.finder.assist.y1 y1Var = this.f430507p;
                if (y1Var != null) {
                    y1Var.b(i17);
                    return;
                }
                return;
            }
            CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = intent != null ? (CaptureDataManager$CaptureVideoNormalModel) intent.getParcelableExtra("KSEGMENTMEDIAINFO") : null;
            if ((captureDataManager$CaptureVideoNormalModel != null ? captureDataManager$CaptureVideoNormalModel.f146448f : null) == null || !com.tencent.mm.vfs.w6.k(captureDataManager$CaptureVideoNormalModel.f146448f)) {
                return;
            }
            ld2.u.p(this, null, null, new w0(this, captureDataManager$CaptureVideoNormalModel.f146448f, null), 3, null);
            return;
        }
        if (i16 == 155001 && i17 == -1) {
            if (intent != null && (data = intent.getData()) != null) {
                strB = data.getPath();
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(strB)) {
                j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
                MMActivity mMActivityA3 = A3();
                ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).getClass();
                String str = com.tencent.mm.plugin.finder.assist.j9.f96809j;
                ((i70.e) oVar).getClass();
                strB = com.tencent.mm.pluginsdk.ui.tools.g7.b(mMActivityA3, intent, str);
            }
            String str2 = strB;
            if (str2 == null) {
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ed(yc2.o1.f434185e);
                return;
            }
            MMActivity mMActivityA32 = A3();
            if (mMActivityA32 != null) {
                com.tencent.mm.plugin.finder.assist.y1 y1Var2 = new com.tencent.mm.plugin.finder.assist.y1(mMActivityA32, 100115);
                this.f430507p = y1Var2;
                com.tencent.mm.plugin.finder.assist.y1.a(y1Var2, str2, com.tencent.mm.plugin.finder.assist.y1.f97190h.a(), 0.75f, mMActivityA32.getResources().getColor(R.color.a3c), true, false, 32, null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }
}
