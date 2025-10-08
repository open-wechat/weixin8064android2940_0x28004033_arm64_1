package ot1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.model.p0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class k extends ArrayAdapter {

    /* renamed from: d */
    public final int f322277d;

    /* renamed from: e */
    public final Context f322278e;

    /* renamed from: f */
    public final p0 f322279f;

    public k(Context context, p0 p0Var) {
        super(context, R.layout.a7h, p0Var.b());
        this.f322277d = context.getResources().getDimensionPixelSize(R.dimen.vt);
        this.f322278e = context;
        this.f322279f = p0Var;
        Iterator it = p0Var.b().iterator();
        while (it.hasNext()) {
            m2.j("MicroMsg.emoji.EmojiSortAdapter", "before sort %s", ((qu1.i) it.next()).b());
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        j jVar;
        if (view == null || view.getTag() == null) {
            view = LayoutInflater.from(this.f322278e).inflate(R.layout.a7h, (ViewGroup) null);
            jVar = new j(this, view);
            view.setTag(jVar);
        } else {
            jVar = (j) view.getTag();
        }
        qu1.p pVar = (qu1.p) getItem(i16);
        if (ru1.k.b(pVar.b())) {
            jVar.f322275c.setText(R.string.c00);
        } else {
            jVar.f322275c.setText(pVar.c());
        }
        if (ru1.k.b(pVar.b())) {
            jVar.f322274b.setImageResource(R.drawable.icon_002_cover);
        } else {
            fj0.e eVar = fj0.e.f229621a;
            gj0.c cVarA = fj0.e.f229622b.a(pVar.a());
            ij0.f fVar = new ij0.f();
            fVar.f270468b = true;
            cVarA.f247284c = fVar.a();
            ((gj0.b) cVarA).c(jVar.f322274b);
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/adapter/EmojiSortAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/emoji/adapter/EmojiSortAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return view;
    }
}
