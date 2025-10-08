package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes9.dex */
public class mb extends BaseAdapter {

    /* renamed from: e */
    public String f61390e;

    /* renamed from: f */
    public final Context f61391f;

    /* renamed from: n */
    public final /* synthetic */ SelectServiceNotifySenderUI f61396n;

    /* renamed from: d */
    public final String f61389d = new String(Character.toChars(91));

    /* renamed from: g */
    public List f61392g = new ArrayList(0);

    /* renamed from: h */
    public List f61393h = new ArrayList();

    /* renamed from: i */
    public volatile boolean f61394i = false;

    /* renamed from: m */
    public final HashMap f61395m = new HashMap();

    public mb(SelectServiceNotifySenderUI selectServiceNotifySenderUI, Context context) {
        this.f61396n = selectServiceNotifySenderUI;
        this.f61391f = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.f61393h == null || this.f61394i) {
            return 0;
        }
        return this.f61393h.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        if (this.f61393h.size() > i16) {
            return (nb) this.f61393h.get(i16);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        ob obVar;
        View viewInflate;
        Context context = this.f61391f;
        if (view == null) {
            viewInflate = View.inflate(context, R.layout.bd5, null);
            obVar = new ob();
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            obVar.f61441a = (ImageView) viewInflate.findViewById(R.id.a_4);
            TextView textView = (TextView) viewInflate.findViewById(R.id.kbq);
            obVar.f61442b = textView;
            textView.setMaxWidth((windowManager.getDefaultDisplay().getWidth() * 2) / 3);
            obVar.f61443c = (TextView) viewInflate.findViewById(R.id.jt4);
            obVar.f61444d = viewInflate.findViewById(R.id.jt6);
            viewInflate.setTag(obVar);
            viewInflate.setOnClickListener(new kb(this));
        } else {
            obVar = (ob) view.getTag();
            viewInflate = view;
        }
        nb nbVar = this.f61393h.size() > i16 ? (nb) this.f61393h.get(i16) : null;
        if (nbVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ServiceNotifyAdapter", "null == item! position:%s, count:%s", Integer.valueOf(i16), Integer.valueOf(getCount()));
            return viewInflate;
        }
        if (i16 < getCount() - 1) {
            View view2 = obVar.f61444d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/chatroom/ui/SelectServiceNotifySenderUI$ServiceNotifyAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/chatroom/ui/SelectServiceNotifySenderUI$ServiceNotifyAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view3 = obVar.f61444d;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/chatroom/ui/SelectServiceNotifySenderUI$ServiceNotifyAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/chatroom/ui/SelectServiceNotifySenderUI$ServiceNotifyAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        com.tencent.mm.storage.d3 d3Var = nbVar.f61421a;
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(obVar.f61441a, d3Var.h1());
        String strK2 = d3Var.k2();
        if (this.f61392g != this.f61393h) {
            fs2.i iVarE = fs2.i.e(strK2, this.f61390e, false, false);
            iVarE.f233073h = obVar.f61442b.getPaint();
            obVar.f61442b.setText(es2.q.d(iVarE).f233078a);
        } else {
            TextView textView2 = obVar.f61442b;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            float textSize = obVar.f61442b.getTextSize();
            ((w90.e) xVar).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strK2, textSize));
        }
        obVar.f61443c.setText(this.f61396n.getString(R.string.idv, Integer.valueOf(nbVar.f61424d)));
        obVar.f61445e = i16;
        return viewInflate;
    }
}
