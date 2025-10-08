package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.TouchableLayout;

/* loaded from: classes2.dex */
public final class v3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderGallerySearchUI f104807d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(FinderGallerySearchUI finderGallerySearchUI) {
        super(0);
        this.f104807d = finderGallerySearchUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f104807d.findViewById(R.id.orv);
        int i16 = R.id.h0r;
        ListView listView = (ListView) q5.b.a(viewFindViewById, R.id.h0r);
        if (listView != null) {
            i16 = R.id.im7;
            LinearLayout linearLayout = (LinearLayout) q5.b.a(viewFindViewById, R.id.im7);
            if (linearLayout != null) {
                i16 = R.id.j8y;
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) q5.b.a(viewFindViewById, R.id.j8y);
                if (coordinatorLayout != null) {
                    i16 = R.id.kcj;
                    TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.kcj);
                    if (textView != null) {
                        i16 = R.id.lqa;
                        RecyclerView recyclerView = (RecyclerView) q5.b.a(viewFindViewById, R.id.lqa);
                        if (recyclerView != null) {
                            i16 = R.id.m6e;
                            RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) q5.b.a(viewFindViewById, R.id.m6e);
                            if (refreshLoadMoreLayout != null) {
                                i16 = R.id.mea;
                                TextView textView2 = (TextView) q5.b.a(viewFindViewById, R.id.mea);
                                if (textView2 != null) {
                                    i16 = R.id.ns4;
                                    ListView listView2 = (ListView) q5.b.a(viewFindViewById, R.id.ns4);
                                    if (listView2 != null) {
                                        TouchableLayout touchableLayout = (TouchableLayout) viewFindViewById;
                                        return new y32.p(touchableLayout, listView, linearLayout, coordinatorLayout, textView, recyclerView, refreshLoadMoreLayout, textView2, listView2, touchableLayout);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
