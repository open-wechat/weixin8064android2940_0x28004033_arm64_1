package xx;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import x90.x;

/* loaded from: classes7.dex */
public class c implements com.tencent.mm.ui.contact.item.c {

    /* renamed from: a */
    public final /* synthetic */ d f428140a;

    public c(d dVar) {
        this.f428140a = dVar;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e1p, viewGroup, false);
        d dVar = this.f428140a;
        b bVar = dVar.A;
        bVar.f428138a = (TextView) viewInflate.findViewById(R.id.gzf);
        bVar.f428139b = (WeImageView) viewInflate.findViewById(R.id.gyt);
        viewInflate.setTag(bVar);
        if (dVar.f193912c) {
            View viewFindViewById = viewInflate.findViewById(R.id.gzg);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundResource(R.color.u);
            }
            TextView textView = bVar.f428138a;
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
        }
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View view, com.tencent.mm.ui.contact.item.d dVar) {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public void c(Context context, com.tencent.mm.ui.contact.item.b bVar, com.tencent.mm.ui.contact.item.d dVar, boolean z16, boolean z17) {
        b bVar2 = (b) bVar;
        String str = ((d) dVar).f428141x;
        TextView textView = bVar2.f428138a;
        if (textView != null) {
            if (str == null || str.length() == 0) {
                textView.setVisibility(8);
            } else {
                x xVar = (x) n0.c(x.class);
                Context context2 = textView.getContext();
                float textSize = textView.getTextSize();
                ((w90.e) xVar).getClass();
                textView.setText(a0.j(context2, str, textSize));
                textView.setVisibility(0);
            }
        }
        if (this.f428140a.f428142y) {
            bVar2.f428139b.setVisibility(0);
        } else {
            bVar2.f428139b.setVisibility(8);
        }
    }
}
