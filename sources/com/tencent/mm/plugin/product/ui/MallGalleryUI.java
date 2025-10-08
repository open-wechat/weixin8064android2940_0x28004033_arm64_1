package com.tencent.mm.plugin.product.ui;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@tw4.a(3)
/* loaded from: classes12.dex */
public class MallGalleryUI extends MallBaseUI {

    /* renamed from: f, reason: collision with root package name */
    public ViewPager f144390f;

    /* renamed from: g, reason: collision with root package name */
    public b0 f144391g;

    /* renamed from: h, reason: collision with root package name */
    public List f144392h;

    /* renamed from: i, reason: collision with root package name */
    public int f144393i = 0;

    /* renamed from: m, reason: collision with root package name */
    public boolean f144394m;

    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String K6() {
        /*
            r5 = this;
            java.util.List r0 = r5.f144392h
            java.lang.String r1 = "MicroMsg.MallGalleryUI"
            r2 = 0
            if (r0 == 0) goto L1b
            int r0 = r0.size()
            int r3 = r5.f144393i
            int r4 = r3 + 1
            if (r0 >= r4) goto L12
            goto L1b
        L12:
            java.util.List r0 = r5.f144392h
            java.lang.Object r0 = r0.get(r3)
            java.lang.String r0 = (java.lang.String) r0
            goto L21
        L1b:
            java.lang.String r0 = "data not ready.retransmit failed"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r2)
            r0 = r2
        L21:
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r3 == 0) goto L2d
            java.lang.String r0 = "invoke error. No current url"
            com.tencent.mm.sdk.platformtools.m2.s(r1, r0, r2)
            return r2
        L2d:
            java.lang.String r0 = com.tencent.mm.plugin.product.ui.o.m(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.product.ui.MallGalleryUI.K6():java.lang.String");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ca8;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        ViewPager viewPager = (ViewPager) findViewById(R.id.j9k);
        this.f144390f = viewPager;
        viewPager.setOnPageChangeListener(new j(this));
        b0 b0Var = new b0(this);
        this.f144391g = b0Var;
        b0Var.f144469g = new k(this);
        this.f144390f.setAdapter(b0Var);
        setBackBtn(new l(this));
        addIconOptionMenu(0, R.raw.icons_outlined_more, new n(this));
    }

    @Override // com.tencent.mm.plugin.product.ui.MallBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        this.f144392h = getIntent().getStringArrayListExtra("keys_img_urls");
        hideTitleView();
        this.f144394m = false;
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        b0 b0Var = this.f144391g;
        List list = this.f144392h;
        b0Var.getClass();
        if (list != null) {
            if (list.size() > 0) {
                b0Var.f144467e = list;
            }
            ArrayList arrayList = b0Var.f144468f;
            if (arrayList == null) {
                b0Var.f144468f = new ArrayList();
            } else {
                arrayList.clear();
            }
            Iterator it = b0Var.f144467e.iterator();
            while (it.hasNext()) {
                b0Var.f144468f.add(new a0(b0Var, (String) it.next()));
            }
        }
        this.f144391g.notifyDataSetChanged();
        List list2 = this.f144392h;
        if (list2 != null) {
            list2.size();
        }
    }
}
