package com.tencent.mm.ui.chatting.gallery;

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes3.dex */
public class a5 extends mw4.a {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f188789b;

    public a5(ImageGalleryUI imageGalleryUI) {
        this.f188789b = imageGalleryUI;
    }

    public final void b(List list, List list2, List list3) {
        if (list2 == null || list3 == null || list2.size() != list3.size()) {
            return;
        }
        for (int i16 = 0; i16 < list2.size(); i16++) {
            View view = (View) list2.get(i16);
            View view2 = (View) list3.get(i16);
            if ((view instanceof ImageView) && (view2 instanceof ImageView)) {
                ImageView imageView = (ImageView) view;
                ImageView imageView2 = (ImageView) view2;
                if (imageView2.getDrawable() != null) {
                    imageView.setImageDrawable(imageView2.getDrawable());
                }
            }
        }
    }

    @Override // mw4.a, android.app.SharedElementCallback
    public void onMapSharedElements(List list, Map map) {
        androidx.lifecycle.o lifecycle;
        if (list != null && map != null) {
            list.clear();
            map.clear();
        }
        Objects.toString(list);
        ImageGalleryUI imageGalleryUI = this.f188789b;
        if (((mw4.j) imageGalleryUI.component(mw4.j.class)).f307417g) {
            mw4.j jVar = (mw4.j) imageGalleryUI.component(mw4.j.class);
            jVar.getClass();
            mw4.d dVar = mw4.d.f307406a;
            AppCompatActivity activity = jVar.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            int intExtra = activity.getIntent().getIntExtra("KEY_EXIT_ACTIVITY", 0);
            mw4.a aVar = null;
            if (intExtra != 0) {
                Set setEntrySet = mw4.d.f307407b.entrySet();
                kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
                Iterator it = setEntrySet.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((Activity) entry.getKey()).hashCode() == intExtra) {
                        Object key = entry.getKey();
                        AppCompatActivity appCompatActivity = key instanceof AppCompatActivity ? (AppCompatActivity) key : null;
                        androidx.lifecycle.n nVarB = (appCompatActivity == null || (lifecycle = appCompatActivity.getLifecycle()) == null) ? null : lifecycle.b();
                        androidx.lifecycle.o lifecycle2 = activity.getLifecycle();
                        androidx.lifecycle.n nVarB2 = lifecycle2 != null ? lifecycle2.b() : null;
                        entry.getKey().getClass();
                        Objects.toString(nVarB);
                        Objects.toString(nVarB2);
                        WeakReference weakReference = ((mw4.b) entry.getValue()).f307403d;
                        if (weakReference != null) {
                            aVar = (mw4.a) weakReference.get();
                        }
                    }
                }
            }
            if (aVar != null) {
                aVar.a(list, map);
            }
            for (Map.Entry entry2 : map.entrySet()) {
                if (entry2.getValue() instanceof ow4.a) {
                    ((ow4.a) entry2.getValue()).q();
                }
            }
        }
        Objects.toString(list);
        super.onMapSharedElements(list, map);
    }

    @Override // mw4.a, android.app.SharedElementCallback
    public void onSharedElementEnd(List list, List list2, List list3) {
        b(list, list2, list3);
        super.onSharedElementEnd(list, list2, list3);
    }

    @Override // mw4.a, android.app.SharedElementCallback
    public void onSharedElementStart(List list, List list2, List list3) {
        b(list, list2, list3);
        super.onSharedElementStart(list, list2, list3);
    }
}
