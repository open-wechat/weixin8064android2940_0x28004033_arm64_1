package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.al2;
import wq4.rj2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderSelfQRCodeUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderSelfQRCodeUI extends MMFinderUI implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int B = 0;
    public ImageView A;

    /* renamed from: q, reason: collision with root package name */
    public String f121059q = "";

    /* renamed from: r, reason: collision with root package name */
    public ImageView f121060r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f121061s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f121062t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f121063u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f121064v;

    /* renamed from: w, reason: collision with root package name */
    public ImageView f121065w;

    /* renamed from: x, reason: collision with root package name */
    public View f121066x;

    /* renamed from: y, reason: collision with root package name */
    public ProgressBar f121067y;

    /* renamed from: z, reason: collision with root package name */
    public View f121068z;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 10;
    }

    public final void T6(String str) {
        ProgressBar progressBar = this.f121067y;
        if (progressBar == null) {
            kotlin.jvm.internal.o.o("loading");
            throw null;
        }
        progressBar.setVisibility(0);
        View view = this.f121068z;
        if (view == null) {
            kotlin.jvm.internal.o.o("refreshArea");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderSelfQRCodeUI", "doGetQRCodeScene", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/FinderSelfQRCodeUI", "doGetQRCodeScene", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((ap.i) bv4.n0.c(ap.i.class)).getClass();
        a20 a20Var = a20.f118939a;
        if (!((Boolean) ((o32.g) ((oh5.n) a20.Dc).getValue()).p()).booleanValue()) {
            rg0.j1.d().g(new g32.g6(str));
            return;
        }
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        al2 al2Var = new al2();
        al2Var.set(5, Integer.valueOf(al2Var.getInteger(5)));
        ap.m0.f((ap.i) mVarC, str, 0, 0L, 0L, al2Var, new xe(this), new ze(this));
    }

    public final void U6(String str) {
        ProgressBar progressBar = this.f121067y;
        if (progressBar == null) {
            kotlin.jvm.internal.o.o("loading");
            throw null;
        }
        progressBar.setVisibility(8);
        View view = this.f121068z;
        if (view == null) {
            kotlin.jvm.internal.o.o("refreshArea");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderSelfQRCodeUI", "handleFailureCallback", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/FinderSelfQRCodeUI", "handleFailureCallback", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            str = getString(R.string.ggb);
        }
        tw4.u7.makeText(this, str, 1).show();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void V6(android.graphics.Bitmap r15, java.lang.String r16) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderSelfQRCodeUI.V6(android.graphics.Bitmap, java.lang.String):void");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b8y;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        String authProfession;
        View viewFindViewById = findViewById(R.id.e_e);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f121060r = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.fuv);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f121061s = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.f40027a85);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f121062t = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.a89);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f121063u = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.f43628sb5);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f121064v = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.f41452g11);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f121065w = (ImageView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.f42798lf2);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f121066x = viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.imd);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f121067y = (ProgressBar) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.g1a);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f121068z = viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.g1b);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.A = (ImageView) viewFindViewById10;
        b32.s1 s1VarB = b32.h.f11556a.b(this.f121059q);
        if (s1VarB != null) {
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarA = p1Var.a();
            oe2.w wVar = new oe2.w(s1VarB.getAvatarUrl(), null, 2, null);
            ImageView imageView = this.f121060r;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("avatarIv");
                throw null;
            }
            dVarA.c(wVar, imageView, p1Var.h(oe2.o1.f319029h));
            TextView textView = this.f121061s;
            if (textView == null) {
                kotlin.jvm.internal.o.o("nickTv");
                throw null;
            }
            textView.setText(s1VarB.G0());
            FinderAuthInfo finderAuthInfo = s1VarB.field_authInfo;
            int authIconType = finderAuthInfo != null ? finderAuthInfo.getAuthIconType() : 0;
            TextView textView2 = this.f121063u;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("authJob");
                throw null;
            }
            textView2.setVisibility(8);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.g1 g1Var = b32.g1.f11555a;
            ImageView imageView2 = this.f121062t;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("authIcon");
                throw null;
            }
            pp2.la.a(g1Var, imageView2, s1VarB.field_authInfo, 0, 4, null);
            if (authIconType <= 0) {
                TextView textView3 = this.f121063u;
                if (textView3 == null) {
                    kotlin.jvm.internal.o.o("authJob");
                    throw null;
                }
                textView3.setVisibility(8);
            } else if (authIconType == 1) {
                ImageView imageView3 = this.f121062t;
                if (imageView3 == null) {
                    kotlin.jvm.internal.o.o("authIcon");
                    throw null;
                }
                imageView3.setVisibility(0);
                TextView textView4 = this.f121063u;
                if (textView4 == null) {
                    kotlin.jvm.internal.o.o("authJob");
                    throw null;
                }
                textView4.setVisibility(0);
                TextView textView5 = this.f121063u;
                if (textView5 == null) {
                    kotlin.jvm.internal.o.o("authJob");
                    throw null;
                }
                FinderAuthInfo finderAuthInfo2 = s1VarB.field_authInfo;
                if (finderAuthInfo2 == null || (authProfession = finderAuthInfo2.getAuthProfession()) == null) {
                    authProfession = "";
                }
                textView5.setText(authProfession);
            } else if (authIconType == 100) {
                TextView textView6 = this.f121063u;
                if (textView6 == null) {
                    kotlin.jvm.internal.o.o("authJob");
                    throw null;
                }
                textView6.setVisibility(8);
            }
            ((ap.i) bv4.n0.c(ap.i.class)).getClass();
            a20 a20Var = a20.f118939a;
            if (!((Boolean) ((o32.g) ((oh5.n) a20.Dc).getValue()).p()).booleanValue()) {
                rg0.j1.d().a(CdnLogic.kAppTypeFestivalVideo, this);
            }
            T6(s1VarB.O0());
            ImageView imageView4 = this.A;
            if (imageView4 == null) {
                kotlin.jvm.internal.o.o("refreshIcon");
                throw null;
            }
            imageView4.setOnClickListener(new af(this, s1VarB));
            View view = this.f121066x;
            if (view == null) {
                kotlin.jvm.internal.o.o("qrcodeContainer");
                throw null;
            }
            TextView textView7 = this.f121061s;
            if (textView7 == null) {
                kotlin.jvm.internal.o.o("nickTv");
                throw null;
            }
            Object text = textView7.getText();
            view.setTag(R.id.e79, text != null ? text : "");
        }
        TextView textView8 = this.f121064v;
        if (textView8 == null) {
            kotlin.jvm.internal.o.o("saveToGalleryTv");
            throw null;
        }
        textView8.setVisibility(8);
        TextView textView9 = this.f121064v;
        if (textView9 == null) {
            kotlin.jvm.internal.o.o("saveToGalleryTv");
            throw null;
        }
        com.tencent.mm.ui.ok.i(textView9.getPaint());
        TextView textView10 = this.f121064v;
        if (textView10 != null) {
            textView10.setOnClickListener(new bf(this));
        } else {
            kotlin.jvm.internal.o.o("saveToGalleryTv");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        String stringExtra = getIntent().getStringExtra("finder_username");
        String str = stringExtra != null ? stringExtra : "";
        this.f121059q = str;
        if (str.length() == 0) {
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            this.f121059q = np2.c.e(context);
        }
        initView();
        setBackBtn(new cf(this));
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderSelfQRCodeUI)).sd(this, qq1.a.Finder);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        ((ap.i) bv4.n0.c(ap.i.class)).getClass();
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) a20.Dc).getValue()).p()).booleanValue()) {
            return;
        }
        rg0.j1.d().s(CdnLogic.kAppTypeFestivalVideo, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSelfQRCodeUI", "errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
        if (i16 != 0 || i17 != 0) {
            U6(str);
            return;
        }
        kotlin.jvm.internal.o.e(n1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.cgi.NetSceneFinderQRCode");
        com.tencent.mm.modelbase.o oVar = ((g32.g6) n1Var).f235470h;
        com.tencent.mm.protobuf.f fVar = oVar != null ? oVar.f66621b.f66604a : null;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderQRCodeResponse");
        com.tencent.mm.protobuf.g byteString = ((rj2) fVar).getByteString(1);
        Bitmap bitmapC = com.tencent.mm.sdk.platformtools.x.C(byteString != null ? byteString.f181696a : null);
        com.tencent.mm.protobuf.f fVar2 = oVar != null ? oVar.f66621b.f66604a : null;
        kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderQRCodeResponse");
        V6(bitmapC, ((rj2) fVar2).getString(2));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(h12.u1.class);
    }
}
