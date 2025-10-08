package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderPoiAddGuideUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderPoiAddGuideUI extends MMFinderUI {

    /* renamed from: q, reason: collision with root package name */
    public CheckBox f103704q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f103705r;

    /* renamed from: s, reason: collision with root package name */
    public Button f103706s;

    /* renamed from: t, reason: collision with root package name */
    public LinearLayout f103707t;

    /* renamed from: u, reason: collision with root package name */
    public ImageView f103708u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f103709v;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45120b52;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        View viewFindViewById = findViewById(R.id.bdi);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f103704q = (CheckBox) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.oot);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f103705r = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.f40200b14);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f103706s = (Button) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.ihy);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f103707t = (LinearLayout) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.f41864hn5);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f103708u = (ImageView) viewFindViewById5;
        boolean z16 = !com.tencent.mm.sdk.platformtools.k2.j();
        if (z16) {
            ImageView imageView = this.f103708u;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("poiGuide");
                throw null;
            }
            imageView.setImageDrawable(getResources().getDrawable(R.drawable.c5h));
        } else {
            ImageView imageView2 = this.f103708u;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("poiGuide");
                throw null;
            }
            imageView2.setImageDrawable(getResources().getDrawable(R.drawable.c5g));
        }
        if (com.tencent.mm.ui.oj.C()) {
            if (z16) {
                ImageView imageView3 = this.f103708u;
                if (imageView3 == null) {
                    kotlin.jvm.internal.o.o("poiGuide");
                    throw null;
                }
                imageView3.setImageDrawable(getResources().getDrawable(R.drawable.c5j));
            } else {
                ImageView imageView4 = this.f103708u;
                if (imageView4 == null) {
                    kotlin.jvm.internal.o.o("poiGuide");
                    throw null;
                }
                imageView4.setImageDrawable(getResources().getDrawable(R.drawable.c5i));
            }
        }
        LinearLayout linearLayout = this.f103707t;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("checkContainer");
            throw null;
        }
        linearLayout.setOnClickListener(new tf(this));
        TextView textView = this.f103705r;
        if (textView == null) {
            kotlin.jvm.internal.o.o("licenseContent");
            throw null;
        }
        textView.setOnClickListener(new uf(this));
        Button button = this.f103706s;
        if (button != null) {
            button.setOnClickListener(new vf(this));
        } else {
            kotlin.jvm.internal.o.o("addButton");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBackBtn(new wf(this));
        setActionbarColor(getResources().getColor(R.color.f35332c));
        setMMTitle("");
        hideActionbarLine();
        initView();
    }
}
