package uk4;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewSmileyGrid;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.smiley.d1;
import java.lang.ref.SoftReference;
import java.util.List;

/* loaded from: classes13.dex */
public class e0 extends androidx.viewpager.widget.a {

    /* renamed from: e */
    public c0 f373925e;

    /* renamed from: d */
    public final SparseArray f373924d = new SparseArray();

    /* renamed from: f */
    public boolean f373926f = false;

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup viewGroup, int i16, Object obj) {
        viewGroup.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        w wVar = (w) this.f373925e.b(0);
        if (wVar.a() * wVar.b() < 1) {
            return 0;
        }
        return (int) Math.ceil((((d1) wVar.f373938b.a()).f182752c != null ? r2.size() : 0) / (wVar.a() * wVar.b()));
    }

    @Override // androidx.viewpager.widget.a
    public int getItemPosition(Object obj) {
        if (this.f373926f) {
            return -2;
        }
        return super.getItemPosition(obj);
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup viewGroup, int i16) {
        View viewInflate;
        SparseArray sparseArray = this.f373924d;
        View view = sparseArray.get(i16) != null ? (View) ((SoftReference) sparseArray.get(i16)).get() : null;
        if (view != null) {
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            viewGroup.addView(view, 0);
            return view;
        }
        w wVar = (w) this.f373925e.b(i16);
        Context context = wVar.f373937a;
        c0 c0Var = wVar.f373938b;
        if (context != null) {
            viewInflate = View.inflate(context, R.layout.d_3, null);
            if (viewInflate instanceof WebViewSmileyGrid) {
                WebViewSmileyGrid webViewSmileyGrid = (WebViewSmileyGrid) viewInflate;
                webViewSmileyGrid.setPanelManager(c0Var);
                List list = ((d1) wVar.f373938b.a()).f182752c;
                webViewSmileyGrid.b(i16, list == null ? 0 : list.size(), wVar.a() * wVar.b(), wVar.a(), wVar.b(), (wVar.f373938b.f373919d - (w.f373940d * wVar.b())) / (wVar.b() + 1));
            }
        } else {
            viewInflate = null;
        }
        if (viewInflate != null) {
            viewGroup.addView(viewInflate, 0);
            sparseArray.put(i16, new SoftReference(viewInflate));
        } else {
            m2.e("MicroMsg.WebViewSmileyViewPagerAdapter", "contentView == null!", null);
        }
        return viewInflate;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    @Override // androidx.viewpager.widget.a
    public void notifyDataSetChanged() {
        this.f373926f = true;
        super.notifyDataSetChanged();
        this.f373926f = false;
    }
}
