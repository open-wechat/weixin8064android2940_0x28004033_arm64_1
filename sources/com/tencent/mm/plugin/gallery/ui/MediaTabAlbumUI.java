package com.tencent.mm.plugin.gallery.ui;

import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.view.AlbumFooterBarView;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import g15.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import je0.c;
import jp1.u;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt2.f;
import oh5.g;
import oh5.h;
import oh5.n;
import qt2.c1;
import qt2.t4;
import qt2.u4;
import rt2.n1;
import rt2.u0;
import rt2.y0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/gallery/ui/MediaTabAlbumUI;", "Lcom/tencent/mm/plugin/gallery/ui/AlbumPreviewUI;", "<init>", "()V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class MediaTabAlbumUI extends AlbumPreviewUI {

    /* renamed from: f2, reason: collision with root package name */
    public static final /* synthetic */ int f130209f2 = 0;

    /* renamed from: c2, reason: collision with root package name */
    public final String f130210c2 = "MicroMsg.MediaTabAlbumUI";

    /* renamed from: d2, reason: collision with root package name */
    public final g f130211d2 = h.a(t4.f340045d);

    /* renamed from: e2, reason: collision with root package name */
    public final g f130212e2 = h.a(new u4(this));

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI
    public void E7(int i16) {
        super.E7(i16);
        if (i16 == 0) {
            G7(true);
        } else {
            G7(false);
        }
    }

    public final void G7(boolean z16) {
        String str = this.f130210c2;
        if (z16) {
            StringBuilder sb6 = new StringBuilder("changeVisibilityAlbumFooterWithSlideOutOfPage hide, ");
            sb6.append(this.f195530e == null);
            m2.j(str, sb6.toString(), null);
            a aVar = this.f195530e;
            if (aVar != null) {
                ((f) aVar).K3();
                return;
            }
            return;
        }
        StringBuilder sb7 = new StringBuilder("changeVisibilityAlbumFooterWithSlideOutOfPage show, ");
        sb7.append(this.f195530e == null);
        m2.j(str, sb7.toString(), null);
        a aVar2 = this.f195530e;
        if (aVar2 != null) {
            ((f) aVar2).M3();
        }
    }

    public final AlbumFooterBarView H7() {
        return (AlbumFooterBarView) ((n) this.f130211d2).getValue();
    }

    @Override // com.tencent.mm.ui.gallery.BaseMediaTabActivity
    public View L6() {
        return H7();
    }

    @Override // com.tencent.mm.ui.gallery.BaseMediaTabActivity
    public void M6(AppCompatActivity activity) {
        o.g(activity, "activity");
        m2.j(this.f130210c2, "onPageSelected: ", null);
        Z6();
        n1 n1Var = (n1) z.f207384a.a(this).a(n1.class);
        Window window = activity.getWindow();
        n1Var.f349494f = window;
        if (window != null) {
            window.clearFlags(1024);
        }
        activity.getWindow().getDecorView().setFitsSystemWindows(true);
    }

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI
    public boolean V6() {
        StringBuilder sb6 = new StringBuilder("checkPermissionOnCreate:");
        g gVar = this.f130212e2;
        sb6.append(((Boolean) ((n) gVar).getValue()).booleanValue());
        m2.j(this.f130210c2, sb6.toString(), null);
        return ((Boolean) ((n) gVar).getValue()).booleanValue();
    }

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI
    public TextView d7() {
        View viewFindViewById = H7().findViewById(R.id.kaq);
        o.f(viewFindViewById, "findViewById(...)");
        return (TextView) viewFindViewById;
    }

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI, com.tencent.mm.ui.MMActivity
    public void initView() throws IllegalAccessException, Resources.NotFoundException, InstantiationException {
        View view;
        String str = this.f130210c2;
        m2.j(str, "initView: start", null);
        super.initView();
        AlbumFooterBarView albumFooterBarViewH7 = H7();
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(albumFooterBarViewH7 != null);
        m2.j("MicroMsg.AlbumPreviewUI", "updateViewRefAboutAlbumFooterBar: %b", objArr);
        if (albumFooterBarViewH7 != null) {
            View viewFindViewById = findViewById(R.id.f39584pn);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI", "updateViewRefAboutAlbumFooterBar", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI", "updateViewRefAboutAlbumFooterBar", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = (TextView) albumFooterBarViewH7.findViewById(R.id.je8);
            this.f130125g = textView;
            textView.setTextSize(0, is4.a.f(this, R.dimen.f36708ia));
            this.f130125g.setOnClickListener(new c1(this));
        }
        androidx.lifecycle.c1 c1VarA = z.f207384a.a(this).a(y0.class);
        o.f(c1VarA, "get(...)");
        y0 y0Var = (y0) c1VarA;
        a aVar = this.f195530e;
        if (aVar != null) {
            view = (View) ((n) ((f) aVar).f314618f).getValue();
            o.f(view, "<get-bottomContainer>(...)");
        } else {
            view = null;
        }
        if (view != null) {
            ((List) ((n) y0Var.f349545g).getValue()).add(new u0(view, 0, 2, null));
            view.getId();
            view.getVisibility();
        }
        m2.j(str, "initView: end", null);
    }

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ImageFolderMgrView imageFolderMgrView = this.f130137r;
        if (imageFolderMgrView == null || !imageFolderMgrView.f130167m) {
            super.onBackPressed();
            return;
        }
        m2.j(this.f130210c2, "onBackPressed: handle folderView expand", null);
        this.f130137r.d();
        playActionBarOperationAreaAnim();
    }

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m2.j(this.f130210c2, "onDestroy", null);
        super.onDestroy();
        lp1.g.f299044a.j("SnsPublishProcess", "selectionPageStaytime_", Long.valueOf(getActivityBrowseTimeMs()), u.f281697e);
    }

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(n1.class);
    }

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI
    public boolean x7() {
        boolean zX7 = super.x7();
        if (!getIntent().getBooleanExtra("key_force_hide_smart_gallery_entry", false)) {
            return zX7;
        }
        m2.j(this.f130210c2, "showSmartGalleryEntry: forceHideEntry", null);
        return false;
    }
}
