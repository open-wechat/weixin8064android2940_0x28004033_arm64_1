package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.p2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import nt0.n8;

/* loaded from: classes7.dex */
public class m extends yp4.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f194644m;

    /* renamed from: n, reason: collision with root package name */
    public final String f194645n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f194646o;

    public m(Context context, String str, String str2, boolean z16) {
        super(context);
        this.f194644m = null;
        this.f194645n = null;
        this.f194646o = false;
        this.f194644m = str;
        this.f194645n = str2;
        this.f194646o = z16;
        g();
    }

    @Override // yp4.b
    public void a() {
    }

    @Override // yp4.b
    public int c() {
        return -1;
    }

    @Override // yp4.b
    public View f(Context context, int i16, ViewGroup viewGroup) {
        return m(n8.b().p().c(this.f194644m, "showtype"), context, viewGroup);
    }

    @Override // yp4.b
    public void i(View view) {
        TextView textView = (TextView) view.findViewById(R.id.bqk);
        pt0.f fVarP = n8.b().p();
        String str = this.f194644m;
        String strC = fVarP.c(str, "wording");
        String strC2 = n8.b().p().c(this.f194645n, "wording");
        if (!x8.K0(strC)) {
            textView.setText(strC);
        } else if (!x8.K0(strC2)) {
            textView.setText(strC2);
        }
        String strC3 = n8.b().p().c(str, "linkname");
        final String strC4 = n8.b().p().c(str, "linksrc");
        TextView textView2 = (TextView) view.findViewById(R.id.bqj);
        if (!x8.K0(strC3)) {
            textView2.setText(strC3);
        }
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.tencent.mm.ui.conversation.banner.m$$a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                m mVar = this.f194647d;
                mVar.getClass();
                ArrayList arrayList = new ArrayList();
                String str2 = strC4;
                arrayList.add(str2);
                arrayList.add(view2);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/ui/conversation/banner/ChattingSecurityBanner", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", mVar, array);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(str2);
                arrayList2.add(view2);
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/ui/conversation/banner/ChattingSecurityBanner", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", mVar, array2);
                Intent intent = new Intent();
                String str3 = mVar.f194644m;
                intent.putExtra("k_username", str3);
                int i16 = mVar.f194646o ? 36 : 39;
                intent.putExtra("showShare", false);
                if (x8.K0(str2)) {
                    intent.putExtra("rawUrl", String.format(p2.f196340a, Integer.valueOf(i16)));
                } else {
                    intent.putExtra("rawUrl", str2);
                }
                intent.putExtra("geta8key_username", str3);
                intent.putExtra("geta8key_scene", 103);
                WeakReference weakReference = mVar.f438412g;
                if (weakReference.get() != null) {
                    oq4.l.j((Context) weakReference.get(), "webview", ".ui.tools.WebViewUI", intent, null);
                }
                ie0.a.h(mVar, "com/tencent/mm/ui/conversation/banner/ChattingSecurityBanner", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                ie0.a.h(mVar, "com/tencent/mm/ui/conversation/banner/ChattingSecurityBanner", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        };
        if ("2".equals(n8.b().p().c(str, "showtype"))) {
            view.setOnClickListener(onClickListener);
        } else {
            textView2.setOnClickListener(onClickListener);
            ((ImageView) view.findViewById(R.id.bqi)).setOnClickListener(new n(this));
        }
    }

    public View m(String str, Context context, ViewGroup viewGroup) {
        return "2".equals(str) ? View.inflate(context, R.layout.f44702y0, viewGroup) : View.inflate(context, R.layout.f44701xz, viewGroup);
    }

    public void n() {
    }
}
