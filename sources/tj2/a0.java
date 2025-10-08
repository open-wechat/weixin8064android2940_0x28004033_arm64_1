package tj2;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderMultiPhotoLayout;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordMediaReportInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
public final class a0 implements hp2.n, gi3.c {
    public Bundle A;

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f364968d;

    /* renamed from: e, reason: collision with root package name */
    public final hp2.o f364969e;

    /* renamed from: f, reason: collision with root package name */
    public View f364970f;

    /* renamed from: g, reason: collision with root package name */
    public FinderMultiPhotoLayout f364971g;

    /* renamed from: h, reason: collision with root package name */
    public ViewGroup f364972h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f364973i;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f364974m;

    /* renamed from: n, reason: collision with root package name */
    public String f364975n;

    /* renamed from: o, reason: collision with root package name */
    public String f364976o;

    /* renamed from: p, reason: collision with root package name */
    public int f364977p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f364978q;

    /* renamed from: r, reason: collision with root package name */
    public ArrayList f364979r;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f364980s;

    /* renamed from: t, reason: collision with root package name */
    public ArrayList f364981t;

    /* renamed from: u, reason: collision with root package name */
    public final ArrayList f364982u;

    /* renamed from: v, reason: collision with root package name */
    public ArrayList f364983v;

    /* renamed from: w, reason: collision with root package name */
    public ArrayList f364984w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f364985x;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f364986y;

    /* renamed from: z, reason: collision with root package name */
    public final ArrayList f364987z;

    public a0(MMActivity activity, hp2.o postDataManager) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(postDataManager, "postDataManager");
        this.f364968d = activity;
        this.f364969e = postDataManager;
        this.f364975n = "";
        this.f364976o = "";
        this.f364978q = new ArrayList();
        new LinkedList();
        this.f364980s = new ArrayList();
        this.f364982u = new ArrayList();
        this.f364985x = oh5.h.a(new o(this));
        this.f364986y = oh5.h.a(x.f365055d);
        this.f364987z = ph5.c0.d(new m());
    }

    public static final void c(a0 a0Var, int i16) throws ClassNotFoundException {
        Object obj = a0Var.f364987z.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        c75.c cVar = (c75.c) obj;
        boolean z16 = cVar instanceof m;
        boolean z17 = true;
        MMActivity mMActivity = a0Var.f364968d;
        if (z16) {
            i1 i1Var = new i1((Context) mMActivity, 1, true);
            i1Var.f198461i = y.f365056d;
            i1Var.f198469q = new z(a0Var);
            i1Var.u();
            return;
        }
        if (cVar instanceof n) {
            Intent intent = new Intent();
            intent.setClassName(mMActivity, "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
            intent.putExtra("sns_gallery_position", i16);
            ArrayList arrayList = a0Var.f364974m;
            if (arrayList != null && !arrayList.isEmpty()) {
                z17 = false;
            }
            if (z17) {
                intent.putExtra("sns_gallery_temp_paths", a0Var.f364979r);
            } else {
                intent.putExtra("sns_gallery_temp_paths", a0Var.f364974m);
            }
            intent.putExtra("key_from_scene", 7);
            mMActivity.startActivityForResult(intent, 8485);
        }
    }

    @Override // gi3.c
    public boolean F0(Context context, Bundle bundle, gi3.b bVar) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    @Override // hp2.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public hp2.q0 a() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 865
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tj2.a0.a():hp2.q0");
    }

    @Override // hp2.n
    public View b() {
        View viewInflate = ad.b(this.f364968d).inflate(R.layout.dcf, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f364970f = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.pyu);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f364971g = (FinderMultiPhotoLayout) viewFindViewById;
        View view = this.f364970f;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(R.id.pyw);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f364972h = (ViewGroup) viewFindViewById2;
        View view2 = this.f364970f;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById3 = view2.findViewById(R.id.pyv);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f364973i = (ImageView) viewFindViewById3;
        FinderMultiPhotoLayout finderMultiPhotoLayout = this.f364971g;
        if (finderMultiPhotoLayout == null) {
            kotlin.jvm.internal.o.o("photoGridView");
            throw null;
        }
        finderMultiPhotoLayout.setAddMode(true);
        e();
        View view3 = this.f364970f;
        if (view3 != null) {
            return view3;
        }
        kotlin.jvm.internal.o.o("rootView");
        throw null;
    }

    public final int d() {
        ArrayList arrayList = this.f364974m;
        if (!(arrayList == null || arrayList.isEmpty())) {
            return 4;
        }
        ArrayList arrayList2 = this.f364979r;
        return !(arrayList2 == null || arrayList2.isEmpty()) ? 2 : 1;
    }

    public final void e() {
        FinderMultiPhotoLayout finderMultiPhotoLayout = this.f364971g;
        if (finderMultiPhotoLayout == null) {
            kotlin.jvm.internal.o.o("photoGridView");
            throw null;
        }
        ArrayList arrayList = this.f364987z;
        finderMultiPhotoLayout.b(arrayList.size());
        FinderMultiPhotoLayout finderMultiPhotoLayout2 = this.f364971g;
        if (finderMultiPhotoLayout2 == null) {
            kotlin.jvm.internal.o.o("photoGridView");
            throw null;
        }
        List<View> childList = finderMultiPhotoLayout2.getChildList();
        int i16 = 0;
        for (Object obj : arrayList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            c75.c cVar = (c75.c) obj;
            View view = childList.get(i16);
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.ui.MMImageView");
            MMImageView mMImageView = (MMImageView) view;
            if (cVar instanceof n) {
                mMImageView.setColorFilter(0);
                mMImageView.setAlpha(1.0f);
                Drawable drawable = mMImageView.getDrawable();
                Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
                if (drawableMutate != null) {
                    drawableMutate.setAlpha(255);
                }
                mMImageView.setPadding(0, 0, 0, 0);
                mMImageView.setOnClickListener(new s(this, i16));
            } else if (cVar instanceof m) {
                mMImageView.setOnClickListener(new t(this, i16));
                float fQ = is4.a.q(this.f364968d);
                if (fQ > 1.4f) {
                    fQ = 1.4f;
                }
                int iIntValue = (int) (((Number) ((oh5.n) this.f364985x).getValue()).intValue() / fQ);
                mMImageView.setPadding(iIntValue, iIntValue, iIntValue, iIntValue);
                mMImageView.setImageDrawable(gk.e(mMImageView.getContext(), R.raw.plus_regular, a3.a(R.color.FG_1)));
            }
            i16 = i17;
        }
    }

    @Override // gi3.c
    public void h3(Context context, CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel, Bundle bundle) {
    }

    @Override // gi3.c
    public void n3(boolean z16, RecordMediaReportInfo recordMediaReportInfo, Bundle bundle) {
    }
}
