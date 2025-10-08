package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.SpinnerAdapter;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.tools.MMGestureGallery;
import com.tencent.mm.ui.vas.VASActivity;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/ui/contact/ContactSayHiImagePreviewUI;", "Lcom/tencent/mm/ui/vas/VASActivity;", "<init>", "()V", "com/tencent/mm/ui/contact/y2", "com/tencent/mm/ui/contact/z2", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class ContactSayHiImagePreviewUI extends VASActivity {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f193486t = 0;

    /* renamed from: e, reason: collision with root package name */
    public MMGestureGallery f193487e;

    /* renamed from: f, reason: collision with root package name */
    public View f193488f;

    /* renamed from: g, reason: collision with root package name */
    public String f193489g;

    /* renamed from: h, reason: collision with root package name */
    public ArrayList f193490h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f193491i;

    /* renamed from: m, reason: collision with root package name */
    public int f193492m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f193493n;

    /* renamed from: o, reason: collision with root package name */
    public y2 f193494o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f193495p = oh5.h.a(new d3(this));

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f193496q = oh5.h.a(new g3(this));

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f193497r = oh5.h.a(new f3(this));

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f193498s = oh5.h.a(new b3(this));

    public final void L6() {
        if (this.f193493n) {
            Intent intent = new Intent();
            intent.putExtra("response_delete", true);
            intent.putExtra("remark_image_path", this.f193490h);
            setResult(-1, intent);
        }
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.e1g;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f193488f = findViewById(R.id.cgc);
        View viewFindViewById = findViewById(R.id.ghs);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type com.tencent.mm.ui.tools.MMGestureGallery");
        this.f193487e = (MMGestureGallery) viewFindViewById;
        setActionbarColor(getContext().getResources().getColor(R.color.BW_0));
        setNavigationbarColor(getContext().getResources().getColor(R.color.BW_0));
        MMGestureGallery mMGestureGallery = this.f193487e;
        kotlin.jvm.internal.o.d(mMGestureGallery);
        mMGestureGallery.setVerticalFadingEdgeEnabled(false);
        MMGestureGallery mMGestureGallery2 = this.f193487e;
        kotlin.jvm.internal.o.d(mMGestureGallery2);
        mMGestureGallery2.setHorizontalFadingEdgeEnabled(false);
        boolean z16 = com.tencent.mm.sdk.platformtools.l1.f182313a;
        y2 y2Var = new y2(this);
        this.f193494o = y2Var;
        y2Var.f194305d = this.f193490h;
        MMGestureGallery mMGestureGallery3 = this.f193487e;
        kotlin.jvm.internal.o.d(mMGestureGallery3);
        mMGestureGallery3.setAdapter((SpinnerAdapter) this.f193494o);
        MMGestureGallery mMGestureGallery4 = this.f193487e;
        kotlin.jvm.internal.o.d(mMGestureGallery4);
        mMGestureGallery4.setSelection(this.f193492m);
        View view = (View) ((oh5.n) this.f193498s).getValue();
        int i16 = this.f193491i ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/contact/ContactSayHiImagePreviewUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/contact/ContactSayHiImagePreviewUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        oh5.g gVar = this.f193496q;
        ((View) ((oh5.n) gVar).getValue()).setOnClickListener(new h3(this));
        ViewGroup.LayoutParams layoutParams = ((View) ((oh5.n) gVar).getValue()).getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = nk.h(this);
        ((View) ((oh5.n) gVar).getValue()).setLayoutParams(layoutParams2);
        setBackBtn(new i3(this));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f193489g = getIntent().getStringExtra("Contact_User");
        this.f193490h = getIntent().getStringArrayListExtra("remark_image_path");
        getIntent().getBooleanExtra("view_temp_remark_image", false);
        this.f193491i = getIntent().getBooleanExtra("view_only", false);
        this.f193492m = getIntent().getIntExtra("selected_item", 0);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f193489g)) {
            finish();
            return;
        }
        initView();
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        setMMTitle("");
        hideActionbarLine();
        hideActionBarOperationArea();
        getController().F0(0);
        getController().J();
        getWindow().getDecorView().setSystemUiVisibility(2);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (i16 != 4 || event.getRepeatCount() != 0) {
            return super.onKeyDown(i16, event);
        }
        L6();
        return true;
    }
}
