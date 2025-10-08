package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.video.LocalVideoCropInfoParcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.o04;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderPreviewCoverUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "com/tencent/mm/plugin/finder/ui/pb", "plugin-finder-publish_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes2.dex */
public final class FinderPreviewCoverUI extends MMFinderUI {
    public static final pb P = new pb(null);
    public String B;
    public String C;
    public int D;
    public long E;
    public byte[] G;
    public byte[] H;
    public int I;
    public String L;
    public String M;
    public int N;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f121011q;

    /* renamed from: r, reason: collision with root package name */
    public ImageView f121012r;

    /* renamed from: s, reason: collision with root package name */
    public View f121013s;

    /* renamed from: t, reason: collision with root package name */
    public View f121014t;

    /* renamed from: u, reason: collision with root package name */
    public View f121015u;

    /* renamed from: v, reason: collision with root package name */
    public ImageView f121016v;

    /* renamed from: w, reason: collision with root package name */
    public View f121017w;

    /* renamed from: y, reason: collision with root package name */
    public boolean f121019y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f121020z;

    /* renamed from: x, reason: collision with root package name */
    public final LinkedList f121018x = new LinkedList();
    public final Intent A = new Intent();
    public int F = 2;

    /* renamed from: J, reason: collision with root package name */
    public sf2.a5 f121010J = new sf2.a5("", "", 0, 1, null, null, 0);
    public qc K = qc.f122006d;

    public static final void T6(FinderPreviewCoverUI finderPreviewCoverUI, qc qcVar, int i16) {
        finderPreviewCoverUI.getClass();
        Intent intent = new Intent();
        o04 o04Var = null;
        if (qb.f122005a[qcVar.ordinal()] == 1) {
            intent.putExtra("cover_style", finderPreviewCoverUI.f121010J.f355253g);
            intent.putExtra("cover_time_ms", finderPreviewCoverUI.f121010J.f355252f);
            intent.putExtra("cover_crop_model", finderPreviewCoverUI.f121010J.f355254h);
            intent.putExtra("cover_word_info_wrap", finderPreviewCoverUI.f121010J.f355255i);
            intent.putExtra("key_full_cover_path", finderPreviewCoverUI.f121010J.f355250d);
            intent.putExtra("key_cover_select_source", finderPreviewCoverUI.f121010J.f355256m);
            if (finderPreviewCoverUI.f121019y && !finderPreviewCoverUI.f121020z) {
                intent.putExtra("key_cover_can_use_profile_cover", true);
                intent.putExtra("key_other_cover_time_ms", finderPreviewCoverUI.E);
                String str = finderPreviewCoverUI.B;
                if (str == null) {
                    kotlin.jvm.internal.o.o("fullCoverUrl");
                    throw null;
                }
                intent.putExtra("key_other_full_cover_path", str);
                intent.putExtra("key_other_cover_select_source", finderPreviewCoverUI.I);
            }
        } else {
            intent.putExtra("cover_style", finderPreviewCoverUI.F);
            intent.putExtra("cover_time_ms", finderPreviewCoverUI.E);
            intent.putExtra("cover_crop_model", finderPreviewCoverUI.G);
            intent.putExtra("cover_word_info_wrap", finderPreviewCoverUI.H);
            String str2 = finderPreviewCoverUI.B;
            if (str2 == null) {
                kotlin.jvm.internal.o.o("fullCoverUrl");
                throw null;
            }
            intent.putExtra("key_full_cover_path", str2);
            intent.putExtra("key_cover_select_source", finderPreviewCoverUI.I);
        }
        o04 o04Var2 = new o04();
        byte[] byteArrayExtra = finderPreviewCoverUI.getIntent().getByteArrayExtra("media_list_");
        if (byteArrayExtra != null) {
            try {
                o04Var2.parseFrom(byteArrayExtra);
                o04Var = o04Var2;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        if (o04Var == null) {
            o04Var = new o04();
        }
        boolean booleanExtra = finderPreviewCoverUI.getIntent().getBooleanExtra("isLongVideoPost", false);
        intent.setClass(finderPreviewCoverUI.getContext(), FinderSelectCoverUI.class);
        intent.putExtra("media_list_", o04Var.toByteArray());
        intent.putExtra("media_list_count", o04Var.getList(0).size());
        intent.putExtra("isLongVideoPost", booleanExtra);
        AppCompatActivity context = finderPreviewCoverUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        np2.c.c(context, intent);
        intent.putExtra("key_cover_scene", qcVar);
        intent.putExtra("key_last_cover_scene", finderPreviewCoverUI.K);
        finderPreviewCoverUI.K = qcVar;
        intent.setClass(finderPreviewCoverUI.getContext(), FinderSelectCoverUI.class);
        finderPreviewCoverUI.getContext().startActivityForResult(intent, i16);
    }

    public static final void U6(FinderPreviewCoverUI finderPreviewCoverUI) {
        int i16 = finderPreviewCoverUI.N - 1;
        finderPreviewCoverUI.N = i16;
        if (i16 <= 0) {
            View view = finderPreviewCoverUI.f121015u;
            if (view != null) {
                view.setEnabled(true);
            } else {
                kotlin.jvm.internal.o.o("previewBtn");
                throw null;
            }
        }
    }

    public static final void V6(FinderPreviewCoverUI finderPreviewCoverUI, Bitmap bitmap) throws Throwable {
        int dimension = (int) finderPreviewCoverUI.getContext().getResources().getDimension(R.dimen.aob);
        int dimension2 = (int) finderPreviewCoverUI.getContext().getResources().getDimension(R.dimen.anb);
        oh5.o oVarN = im2.e0.f270956a.n(bitmap.getWidth(), bitmap.getHeight(), finderPreviewCoverUI.F);
        float fIntValue = ((Number) oVarN.f319917f).intValue() / ((Number) oVarN.f319916e).floatValue();
        ImageView imageView = finderPreviewCoverUI.f121011q;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("profileImageView");
            throw null;
        }
        imageView.getLayoutParams().height = (int) (dimension * fIntValue);
        ImageView imageView2 = finderPreviewCoverUI.f121011q;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("profileImageView");
            throw null;
        }
        imageView2.setScaleType(ImageView.ScaleType.values()[((Number) oVarN.f319915d).intValue()]);
        ImageView imageView3 = finderPreviewCoverUI.f121011q;
        if (imageView3 == null) {
            kotlin.jvm.internal.o.o("profileImageView");
            throw null;
        }
        imageView3.requestLayout();
        ImageView imageView4 = finderPreviewCoverUI.f121011q;
        if (imageView4 == null) {
            kotlin.jvm.internal.o.o("profileImageView");
            throw null;
        }
        imageView4.setImageBitmap(bitmap);
        Bitmap bitmapA = P.a(bitmap, dimension, dimension2);
        ImageView imageView5 = finderPreviewCoverUI.f121016v;
        if (imageView5 != null) {
            imageView5.setImageBitmap(bitmapA);
        } else {
            kotlin.jvm.internal.o.o("blurImageView");
            throw null;
        }
    }

    public static final void W6(FinderPreviewCoverUI finderPreviewCoverUI, Bitmap bitmap) {
        ImageView imageView = finderPreviewCoverUI.f121012r;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("shareImageView");
            throw null;
        }
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        ImageView imageView2 = finderPreviewCoverUI.f121012r;
        if (imageView2 != null) {
            imageView2.setImageBitmap(bitmap);
        } else {
            kotlin.jvm.internal.o.o("shareImageView");
            throw null;
        }
    }

    public final void X6() {
        this.N++;
        View view = this.f121015u;
        if (view != null) {
            view.setEnabled(false);
        } else {
            kotlin.jvm.internal.o.o("previewBtn");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        boolean z16 = this.f121019y;
        Intent intent = this.A;
        if (z16) {
            intent.putExtra("RESULT_IS_SET_PROFILE_COVER", true);
            String str = this.B;
            if (str == null) {
                kotlin.jvm.internal.o.o("fullCoverUrl");
                throw null;
            }
            intent.putExtra("RESULT_COVER_FULL_PATH", str);
            intent.putExtra("RESULT_COVER_QUALITY", this.D);
            intent.putExtra("RESULT_COVER_STYLE", this.F);
            intent.putExtra("RESULT_COVER_TIME_MS", this.E);
            intent.putExtra("key_cover_select_source", this.I);
            intent.putExtra("RESULT_COVER_WORD_INFO_WRAP", this.H);
        }
        if (this.f121010J.f355251e.length() > 0) {
            intent.putExtra("RESULT_IS_SET_SHARE_COVER", true);
        }
        intent.putExtra("key_share_cover_item", this.f121010J);
        setResult(0, intent);
        super.finish();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.e6m;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        View viewFindViewById = findViewById(R.id.t3u);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f121011q = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f41421t41);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f121012r = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.t3t);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f121013s = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.f41420t40);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f121014t = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.ros);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f121015u = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.t3r);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f121016v = (ImageView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.svs);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f121017w = viewFindViewById7;
        viewFindViewById7.setOnClickListener(new rb(this));
        View view = this.f121013s;
        if (view == null) {
            kotlin.jvm.internal.o.o("profileEditBtn");
            throw null;
        }
        view.setOnClickListener(new sb(this));
        View view2 = this.f121014t;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("shareEditBtn");
            throw null;
        }
        view2.setOnClickListener(new tb(this));
        View view3 = this.f121015u;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("previewBtn");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderPreviewCoverUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/ui/FinderPreviewCoverUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f121015u;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("previewBtn");
            throw null;
        }
        view4.setEnabled(false);
        View view5 = this.f121015u;
        if (view5 != null) {
            view5.setOnClickListener(new ub(this));
        } else {
            kotlin.jvm.internal.o.o("previewBtn");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (intent != null) {
            d05.u uVar = d05.u.f207372a;
            if (i16 != 1001) {
                if (i16 == 1002 && intent.getBooleanExtra("key_is_set_cover", false)) {
                    this.f121020z = true;
                    sf2.a5 a5Var = this.f121010J;
                    String stringExtra = intent.getStringExtra("RESULT_COVER_FULL_PATH");
                    if (stringExtra == null) {
                        stringExtra = "";
                    }
                    a5Var.getClass();
                    a5Var.f355250d = stringExtra;
                    sf2.a5 a5Var2 = this.f121010J;
                    String stringExtra2 = intent.getStringExtra("RESULT_COVER_PATH");
                    if (stringExtra2 == null) {
                        stringExtra2 = "";
                    }
                    a5Var2.getClass();
                    a5Var2.f355251e = stringExtra2;
                    this.f121010J.f355253g = intent.getIntExtra("RESULT_COVER_STYLE", 0);
                    this.f121010J.f355252f = intent.getLongExtra("RESULT_COVER_TIME_MS", 0L);
                    this.f121010J.f355256m = intent.getIntExtra("key_cover_select_source", 0);
                    this.f121010J.f355254h = intent.getByteArrayExtra("RESULT_COVER_CROP_MODEL");
                    this.f121010J.f355255i = intent.getByteArrayExtra("RESULT_COVER_WORD_INFO_WRAP");
                    String str = this.f121010J.f355251e;
                    if (str.length() == 0) {
                        return;
                    }
                    this.M = str;
                    oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) uVar.e(pp2.f5.class).c(oe2.r4.class))).H).getValue());
                    ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                    gj0.c cVarD = m1Var.d(new oe2.z3(str, f40.f119621e));
                    X6();
                    cVarD.f247285d = new zb(this);
                    ((gj0.b) cVarD).a();
                    return;
                }
                return;
            }
            if (intent.getBooleanExtra("key_is_set_cover", false)) {
                this.f121019y = true;
                String stringExtra3 = intent.getStringExtra("RESULT_COVER_FULL_PATH");
                if (stringExtra3 == null) {
                    stringExtra3 = "";
                }
                this.B = stringExtra3;
                String stringExtra4 = intent.getStringExtra("RESULT_COVER_PATH");
                if (stringExtra4 == null) {
                    stringExtra4 = "";
                }
                this.C = stringExtra4;
                Intent intent2 = this.A;
                intent2.putExtra("RESULT_COVER_PATH", stringExtra4);
                this.D = intent.getIntExtra("RESULT_COVER_QUALITY", 0);
                LocalVideoCropInfoParcelable localVideoCropInfoParcelable = (LocalVideoCropInfoParcelable) intent.getParcelableExtra("RESULT_CROP_INFO");
                if (localVideoCropInfoParcelable != null) {
                    intent2.putExtra("RESULT_CROP_INFO", localVideoCropInfoParcelable);
                }
                this.F = intent.getIntExtra("RESULT_COVER_STYLE", 0);
                this.E = intent.getLongExtra("RESULT_COVER_TIME_MS", 0L);
                this.I = intent.getIntExtra("key_cover_select_source", 0);
                this.G = intent.getByteArrayExtra("RESULT_COVER_CROP_MODEL");
                this.H = intent.getByteArrayExtra("RESULT_COVER_WORD_INFO_WRAP");
                String str2 = this.C;
                if (str2 == null) {
                    kotlin.jvm.internal.o.o("coverUrl");
                    throw null;
                }
                if (str2.length() == 0) {
                    return;
                }
                this.L = str2;
                oe2.m1 m1Var2 = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) uVar.e(pp2.f5.class).c(oe2.r4.class))).H).getValue());
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                gj0.c cVarD2 = m1Var2.d(new oe2.z3(str2, f40.f119621e));
                X6();
                cVarD2.f247285d = new xb(this);
                ((gj0.b) cVarD2).a();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0277  */
    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r17) {
        /*
            Method dump skipped, instructions count: 709
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderPreviewCoverUI.onCreate(android.os.Bundle):void");
    }
}
