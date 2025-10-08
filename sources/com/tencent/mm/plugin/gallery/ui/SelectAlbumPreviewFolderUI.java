package com.tencent.mm.plugin.gallery.ui;

import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$ImageMediaItem;
import com.tencent.mm.ui.MMActivity;
import ft2.j1;
import ft2.p0;
import java.util.ArrayList;
import java.util.LinkedList;
import qt2.c5;
import qt2.d5;
import qt2.e5;
import tw4.a;

@a(19)
/* loaded from: classes10.dex */
public class SelectAlbumPreviewFolderUI extends MMActivity implements j1 {

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f130213e = new ArrayList(10);

    /* renamed from: f, reason: collision with root package name */
    public e5 f130214f;

    /* renamed from: g, reason: collision with root package name */
    public RecyclerView f130215g;

    /* renamed from: h, reason: collision with root package name */
    public GalleryItem$AlbumItem f130216h;

    /* renamed from: i, reason: collision with root package name */
    public String f130217i;

    public static String K6(SelectAlbumPreviewFolderUI selectAlbumPreviewFolderUI) {
        selectAlbumPreviewFolderUI.getClass();
        return p0.j().f233544g == 1 ? selectAlbumPreviewFolderUI.getString(R.string.fi_) : p0.j().f233544g == 3 ? selectAlbumPreviewFolderUI.getString(R.string.fia) : selectAlbumPreviewFolderUI.getString(R.string.fib);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cjs;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        p0.j().f233538a.remove(this);
        p0.j().f233538a.add(this);
        p0.j().d();
        this.f130215g = (RecyclerView) findViewById(R.id.f41528ga5);
        this.f130214f = new e5(this, this);
        this.f130215g.setLayoutManager(new LinearLayoutManager(this));
        this.f130215g.setAdapter(this.f130214f);
        this.f130217i = getIntent().getStringExtra("select_folder_name");
        GalleryItem$AlbumItem galleryItem$AlbumItem = new GalleryItem$AlbumItem("", 0);
        this.f130216h = galleryItem$AlbumItem;
        galleryItem$AlbumItem.f130033i = new GalleryItem$ImageMediaItem();
        String string = getString(R.string.f46381u7);
        setMMTitle(string != null ? string : "");
        setBackBtn(new c5(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        p0.j().f233538a.remove(this);
    }

    @Override // ft2.j1
    public void v6(LinkedList linkedList) {
        p0.m().c(new d5(this, linkedList));
    }
}
