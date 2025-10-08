package com.tencent.mm.plugin.emoji.ui.picker;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.ui.widget.MMTextView;
import ea.i;
import g4.b3;
import iu1.b;
import iu1.c;
import iu1.d;
import iu1.e;
import j45.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import qt2.c2;
import t45.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/emoji/ui/picker/EmojiMediaPickerUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EmojiMediaPickerUI extends MMSecDataActivity {

    /* renamed from: e, reason: collision with root package name */
    public GalleryTabTittleView f92674e;

    /* renamed from: f, reason: collision with root package name */
    public c2 f92675f;

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.f34573p, R.anim.f34702dd);
        a.f361446a = 0;
        a.f361447b = null;
        a.f361448c = -1;
        a.f361449d = false;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dbx;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBackPressed() {
        /*
            r3 = this;
            qt2.c2 r0 = r3.f92675f
            if (r0 == 0) goto Lf
            r1 = r0
            com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI r1 = (com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI) r1
            com.tencent.mm.plugin.gallery.ui.ImageFolderMgrView r1 = r1.f130137r
            boolean r1 = r1.f130167m
            r2 = 1
            if (r1 != r2) goto Lf
            goto L10
        Lf:
            r2 = 0
        L10:
            if (r2 == 0) goto L1c
            if (r0 == 0) goto L1f
            com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI r0 = (com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI) r0
            com.tencent.mm.plugin.gallery.ui.ImageFolderMgrView r0 = r0.f130137r
            r0.d()
            goto L1f
        L1c:
            super.onBackPressed()
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emoji.ui.picker.EmojiMediaPickerUI.onBackPressed():void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        int color = getResources().getColor(R.color.f35993rn);
        getWindow().setStatusBarColor(color);
        new b3(getWindow(), getWindow().getDecorView()).f235877a.e(false);
        getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() & (-8193));
        hideTitleView();
        setNavigationbarColor(color);
        getWindow().getDecorView().setTag(R.id.p28, this);
        getWindow().getDecorView().setTag(R.id.p2_, this);
        TabLayout tabLayout = (TabLayout) findViewById(R.id.pvq);
        ViewPager viewPager = (ViewPager) findViewById(R.id.pvp);
        findViewById(R.id.pvo).setOnClickListener(new iu1.a(this));
        this.f92674e = new GalleryTabTittleView(this, null);
        MMTextView mMTextView = new MMTextView(getContext());
        mMTextView.setText(R.string.ldh);
        mMTextView.setTextColor(mMTextView.getResources().getColorStateList(R.color.f35743ac2));
        mMTextView.setTextColor(mMTextView.getResources().getColor(R.color.BW_100_Alpha_0_3));
        mMTextView.setGravity(17);
        mMTextView.setTextSize(0, mMTextView.getResources().getDimensionPixelSize(R.dimen.f36708ia));
        i iVarL = tabLayout.l();
        GalleryTabTittleView galleryTabTittleView = this.f92674e;
        if (galleryTabTittleView == null) {
            o.o("galleryTitleView");
            throw null;
        }
        iVarL.f219940f = galleryTabTittleView;
        iVarL.g();
        tabLayout.b(iVarL);
        i iVarL2 = tabLayout.l();
        iVarL2.f219940f = mMTextView;
        iVarL2.g();
        tabLayout.b(iVarL2);
        Intent intent = getIntent();
        intent.putExtra("max_select_count", 1);
        intent.putExtra("query_source_type", 11);
        intent.putExtra("is_from_emoji_ALBUM", true);
        intent.putExtra("query_media_type", 3);
        intent.putExtra("need_to_clear_top", true);
        intent.putExtra("show_header_view", false);
        intent.addFlags(67108864);
        GalleryTabFragment galleryTabFragment = (GalleryTabFragment) o0.a(AlbumPreviewUI.class, getIntent(), false, false, false, GalleryTabFragment.class, 28, null);
        FinderTabFragment finderTabFragment = new FinderTabFragment();
        GalleryTabTittleView galleryTabTittleView2 = this.f92674e;
        if (galleryTabTittleView2 == null) {
            o.o("galleryTitleView");
            throw null;
        }
        galleryTabTittleView2.setOnClickListener(new b(tabLayout, this));
        tabLayout.a(new c(viewPager, mMTextView, this));
        viewPager.setAdapter(new e(galleryTabFragment, finderTabFragment, getSupportFragmentManager()));
        viewPager.addOnPageChangeListener(new d(tabLayout, this));
    }
}
