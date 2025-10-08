package cl3;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.magicbrush.api.WxaMagicPkgInfo;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class c2 extends BaseAdapter {

    /* renamed from: d */
    public List f24777d;

    /* renamed from: e */
    public final List f24778e;

    /* renamed from: f */
    public final Activity f24779f;

    public c2(List list, List biz, Activity context) {
        kotlin.jvm.internal.o.g(biz, "biz");
        kotlin.jvm.internal.o.g(context, "context");
        this.f24777d = list;
        this.f24778e = biz;
        this.f24779f = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f24778e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (String) this.f24778e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup parent) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (view == null) {
            view = View.inflate(parent.getContext(), R.layout.dd2, null);
            view.setTag(new b2(this, view));
        }
        Object tag = view.getTag();
        b2 b2Var = tag instanceof b2 ? (b2) tag : null;
        if (b2Var != null) {
            String str = (String) this.f24778e.get(i16);
            b2Var.f24762d.setText(str);
            List list = this.f24777d;
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    WxaMagicPkgInfo wxaMagicPkgInfo = (WxaMagicPkgInfo) it.next();
                    String str2 = wxaMagicPkgInfo.f139145d;
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
                    boolean zEquals = str2.equals(lowerCase);
                    TextView textView = b2Var.f24764f;
                    TextView textView2 = b2Var.f24763e;
                    if (zEquals) {
                        textView2.setText(wxaMagicPkgInfo.f139147f);
                        textView.setText(wxaMagicPkgInfo.f139153o);
                        break;
                    }
                    textView2.setText("");
                    textView.setText("");
                }
            }
        }
        return view;
    }
}
