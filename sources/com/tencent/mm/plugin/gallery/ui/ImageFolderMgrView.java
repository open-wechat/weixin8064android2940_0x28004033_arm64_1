package com.tencent.mm.plugin.gallery.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.ui.picker.EmojiMediaPickerUI;
import com.tencent.mm.plugin.emoji.ui.picker.GalleryTabTittleView;
import com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.PrivateAlbumItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.mm.vfs.w6;
import ft2.j1;
import ft2.p0;
import ht2.b;
import ht2.c;
import ie0.a;
import iu1.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.o;
import ph5.n0;
import qt2.a2;
import qt2.a3;
import qt2.b2;
import qt2.b3;
import qt2.c3;
import qt2.d0;
import qt2.d3;
import qt2.e3;
import qt2.t2;
import qt2.u2;
import qt2.v2;
import qt2.w2;
import qt2.y1;
import qt2.y2;

/* loaded from: classes10.dex */
public class ImageFolderMgrView extends LinearLayout implements j1, AdapterView.OnItemClickListener {

    /* renamed from: d */
    public b3 f130161d;

    /* renamed from: e */
    public FrameLayout f130162e;

    /* renamed from: f */
    public View f130163f;

    /* renamed from: g */
    public RoundedCornerFrameLayout f130164g;

    /* renamed from: h */
    public ListView f130165h;

    /* renamed from: i */
    public a2 f130166i;

    /* renamed from: m */
    public boolean f130167m;

    /* renamed from: n */
    public boolean f130168n;

    /* renamed from: o */
    public j1 f130169o;

    /* renamed from: p */
    public final LinkedList f130170p;

    /* renamed from: q */
    public PrivateAlbumItem f130171q;

    /* renamed from: r */
    public d3 f130172r;

    /* renamed from: s */
    public c3 f130173s;

    public ImageFolderMgrView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f130161d = null;
        this.f130167m = false;
        this.f130168n = false;
        this.f130170p = new LinkedList();
        this.f130171q = null;
        setOrientation(1);
        this.f130162e = new FrameLayout(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        this.f130162e.setVisibility(8);
        addView(this.f130162e, layoutParams);
        View view = new View(getContext());
        this.f130163f = view;
        view.setBackgroundColor(-872415232);
        this.f130163f.setOnClickListener(new v2(this));
        this.f130162e.addView(this.f130163f, new FrameLayout.LayoutParams(-1, -1));
        RoundedCornerFrameLayout roundedCornerFrameLayout = new RoundedCornerFrameLayout(getContext());
        this.f130164g = roundedCornerFrameLayout;
        roundedCornerFrameLayout.b(0.0f, 0.0f, lk.a(getContext(), 8), lk.a(getContext(), 8));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.a1w);
        layoutParams2.gravity = 48;
        this.f130162e.addView(this.f130164g, layoutParams2);
        ListView listView = new ListView(getContext());
        this.f130165h = listView;
        listView.setCacheColorHint(0);
        this.f130165h.setOnItemClickListener(this);
        this.f130164g.addView(this.f130165h, new RelativeLayout.LayoutParams(-1, -2));
        a2 a2Var = new a2(getContext());
        this.f130166i = a2Var;
        this.f130165h.setAdapter((ListAdapter) a2Var);
        this.f130169o = new w2(this);
        getViewTreeObserver().addOnPreDrawListener(new y2(this));
    }

    public final void a(boolean z16) {
        if (this.f130167m == z16 || this.f130168n) {
            return;
        }
        if (this.f130167m) {
            this.f130168n = true;
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, -1.0f);
            translateAnimation.setDuration(300L);
            translateAnimation.setAnimationListener(new u2(this));
            this.f130165h.startAnimation(translateAnimation);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setFillAfter(true);
            alphaAnimation.setDuration(300L);
            this.f130163f.startAnimation(alphaAnimation);
            return;
        }
        this.f130168n = true;
        this.f130162e.setVisibility(0);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation2.setDuration(300L);
        this.f130163f.startAnimation(alphaAnimation2);
        TranslateAnimation translateAnimation2 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, -1.0f, 1, 0.0f);
        translateAnimation2.setDuration(300L);
        translateAnimation2.setAnimationListener(new t2(this));
        this.f130165h.startAnimation(translateAnimation2);
    }

    public void b(List list, b bVar) {
        GalleryItem$AlbumItem galleryItem$AlbumItem;
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        GalleryItem$AlbumItem galleryItem$AlbumItem2 = null;
        while (it.hasNext()) {
            b bVar2 = (b) it.next();
            o.g(bVar2, "<this>");
            if (bVar2 instanceof c) {
                galleryItem$AlbumItem = ((c) bVar2).f264809g;
            } else {
                List list2 = bVar2.f264804b;
                galleryItem$AlbumItem = new GalleryItem$AlbumItem(bVar2.f264803a, list2.size());
                galleryItem$AlbumItem.o(bVar2.f264805c);
                galleryItem$AlbumItem.f130033i = (GalleryItem$MediaItem) n0.Y(list2, 0);
                galleryItem$AlbumItem.f130034m = bVar2.f264806d;
                galleryItem$AlbumItem.f130035n = bVar2.f264807e == 2;
            }
            linkedList.add(galleryItem$AlbumItem);
            if (bVar != null && bVar2 == bVar) {
                galleryItem$AlbumItem2 = galleryItem$AlbumItem;
            }
        }
        this.f130166i.d(linkedList);
        if (galleryItem$AlbumItem2 != null) {
            a2 a2Var = this.f130166i;
            String str = galleryItem$AlbumItem2.f130031g;
            a2Var.getClass();
            boolean z16 = x8.f182599a;
            String str2 = galleryItem$AlbumItem2.f130028d;
            if (str2 == null) {
                str2 = "";
            }
            a2Var.f339721f = str2;
            a2Var.f339722g = str;
        }
        this.f130166i.notifyDataSetChanged();
    }

    public GalleryItem$AlbumItem c(int i16) {
        GalleryItem$AlbumItem item = this.f130166i.getItem(i16);
        if (item == null) {
            m2.j("MicroMsg.ImageFolderMgrView", "toSelectItemByPos, get folder failed:" + i16, null);
            return null;
        }
        m2.j("MicroMsg.ImageFolderMgrView", "toSelectItemByPos: %d", Integer.valueOf(i16));
        a(false);
        b3 b3Var = this.f130161d;
        if (b3Var != null) {
            AlbumPreviewUI albumPreviewUI = ((d0) b3Var).f339779a;
            albumPreviewUI.N1 = item;
            b2 b2Var = albumPreviewUI.P1;
            if (b2Var != null) {
                EmojiMediaPickerUI emojiMediaPickerUI = ((f) b2Var).f272474a;
                GalleryTabTittleView galleryTabTittleView = emojiMediaPickerUI.f92674e;
                if (galleryTabTittleView == null) {
                    o.o("galleryTitleView");
                    throw null;
                }
                galleryTabTittleView.a();
                GalleryTabTittleView galleryTabTittleView2 = emojiMediaPickerUI.f92674e;
                if (galleryTabTittleView2 == null) {
                    o.o("galleryTitleView");
                    throw null;
                }
                String nickName = item.f130029e;
                o.f(nickName, "nickName");
                galleryTabTittleView2.f92676d.setText(nickName);
            }
        }
        a2 a2Var = this.f130166i;
        String str = item.f130031g;
        a2Var.getClass();
        boolean z16 = x8.f182599a;
        String str2 = item.f130028d;
        if (str2 == null) {
            str2 = "";
        }
        a2Var.f339721f = str2;
        a2Var.f339722g = str;
        this.f130166i.notifyDataSetChanged();
        return item;
    }

    public void d() {
        a(!this.f130167m);
        a2 a2Var = this.f130166i;
        LinkedList linkedList = a2Var.f339720e;
        if (linkedList == null || linkedList.size() == 0 || !a2Var.f339723h) {
            return;
        }
        for (int i16 = 0; i16 < a2Var.f339720e.size(); i16++) {
            GalleryItem$AlbumItem galleryItem$AlbumItem = (GalleryItem$AlbumItem) a2Var.f339720e.get(i16);
            if (galleryItem$AlbumItem != null && galleryItem$AlbumItem.f130036o) {
                p0.m().d(new y1(a2Var, new AtomicReference(galleryItem$AlbumItem)));
            }
        }
    }

    public String getSelectedAlbumName() {
        return this.f130166i.f339721f;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/gallery/ui/ImageFolderMgrView", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        c(i16);
        a.h(this, "com/tencent/mm/plugin/gallery/ui/ImageFolderMgrView", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }

    public void setFavItemCount(int i16) {
        this.f130166i.getClass();
        e3 e3Var = new e3(null);
        e3Var.f339797d = new WeakReference(this.f130166i);
        p0.m().c(e3Var);
    }

    public void setFolderAlbumDialogDismiss(c3 c3Var) {
        this.f130173s = c3Var;
    }

    public void setListener(b3 b3Var) {
        this.f130161d = b3Var;
    }

    public void setOnFolderStateChanged(d3 d3Var) {
        this.f130172r = d3Var;
    }

    public void setupEnableCheckMediaCount(Boolean bool) {
        this.f130166i.f339723h = bool.booleanValue();
    }

    @Override // ft2.j1
    public void v6(LinkedList linkedList) {
        m2.j("MicroMsg.ImageFolderMgrView", "onQueryAlbumFinished, %s, size: %s.", this, Integer.valueOf(linkedList.size()));
        p0.j().f233538a.remove(this);
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            GalleryItem$AlbumItem galleryItem$AlbumItem = (GalleryItem$AlbumItem) it.next();
            if (w6.k(galleryItem$AlbumItem.m())) {
                linkedList2.add(galleryItem$AlbumItem);
            }
        }
        p0.m().c(new a3(this, linkedList2));
    }
}
