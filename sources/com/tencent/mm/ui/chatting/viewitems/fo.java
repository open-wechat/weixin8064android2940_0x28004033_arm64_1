package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GetStaticMapEvent;
import com.tencent.mm.autogen.events.LocationServerEvent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class fo extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public LinearLayout f191046b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f191047c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f191048d;

    /* renamed from: e, reason: collision with root package name */
    public ProgressBar f191049e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f191050f;

    /* renamed from: g, reason: collision with root package name */
    public ProgressBar f191051g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f191052h;

    public static boolean b(String str, nx4.c cVar) {
        return (str == null || str.equals("") || str.equals(cVar.q().getString(R.string.ggu))) ? false : true;
    }

    public static void c(fo foVar, com.tencent.mm.storage.i8 i8Var, boolean z16, nx4.c cVar, eo eoVar, View.OnLongClickListener onLongClickListener) {
        if (foVar == null) {
            return;
        }
        foVar.f191046b.setVisibility(8);
        int iB = is4.a.b(cVar.g(), com.tencent.mm.plugin.appbrand.jsapi.i6.CTRL_INDEX);
        int iB2 = is4.a.b(cVar.g(), 90);
        foVar.f191047c.setMaxLines(1);
        foVar.f191048d.setMaxLines(1);
        foVar.f191048d.setText("");
        LocationServerEvent locationServerEvent = new LocationServerEvent();
        dl.fj fjVar = locationServerEvent.f51828g;
        fjVar.f212803a = 1;
        fjVar.f212805c = i8Var;
        locationServerEvent.e();
        dl.gj gjVar = locationServerEvent.f51829h;
        String str = gjVar.f212930a;
        String str2 = gjVar.f212931b;
        if ((str != null || b(str2, cVar)) && ((str == null || !str.equals("") || b(str2, cVar)) && (str == null || !str.equals("err_not_started")))) {
            foVar.f191051g.setVisibility(8);
            foVar.f191046b.setVisibility(0);
            if (b(str2, cVar)) {
                foVar.f191047c.setVisibility(0);
                foVar.f191047c.setText(str2);
                if (str == null || str.equals("")) {
                    foVar.f191048d.setVisibility(8);
                } else {
                    foVar.f191048d.setVisibility(0);
                    foVar.f191048d.setText(str);
                }
            } else {
                foVar.f191047c.setMaxLines(2);
                foVar.f191047c.setText("" + str);
                foVar.f191048d.setVisibility(8);
            }
        } else {
            foVar.f191051g.setVisibility(8);
            foVar.f191046b.setVisibility(0);
            foVar.f191047c.setText(R.string.ggg);
            foVar.f191048d.setText("");
        }
        ImageView imageView = foVar.f191050f;
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        imageView.setImageBitmap(com.tencent.mm.modelimage.c2.ya().I3(R.drawable.bjc, R.drawable.cba, iB, iB2, z16));
        GetStaticMapEvent getStaticMapEvent = new GetStaticMapEvent();
        dl.ug ugVar = getStaticMapEvent.f51765g;
        ugVar.f214242a = i8Var;
        ugVar.f214247f = iB;
        ugVar.f214248g = iB2;
        ugVar.f214246e = R.drawable.cba;
        ugVar.f214243b = foVar.f191050f;
        ugVar.f214245d = foVar.f191049e;
        ugVar.f214244c = foVar.f191052h;
        getStaticMapEvent.e();
        foVar.clickArea.setTag(new gt(i8Var, cVar.B(), foVar, null));
        foVar.clickArea.setOnClickListener(eoVar);
        foVar.clickArea.setOnLongClickListener(onLongClickListener);
        foVar.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
    }

    public g0 a(View view, boolean z16) {
        super.create(view);
        this.timeTV = (TextView) view.findViewById(R.id.f40375br1);
        this.f191048d = (TextView) view.findViewById(R.id.bp6);
        this.f191047c = (TextView) view.findViewById(R.id.bp8);
        this.f191046b = (LinearLayout) view.findViewById(R.id.bp7);
        this.f191049e = (ProgressBar) view.findViewById(R.id.f40365bp1);
        this.clickArea = view.findViewById(R.id.bkg);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        this.f191050f = (ImageView) view.findViewById(R.id.bp5);
        this.f191051g = (ProgressBar) view.findViewById(R.id.f40368bp4);
        this.f191052h = (ImageView) view.findViewById(R.id.bkp);
        if (js4.d.b()) {
            this.f191052h.setImageResource(R.drawable.c8k);
        }
        if (!z16) {
            this.stateIV = (ImageView) view.findViewById(R.id.bqx);
        }
        this.f191047c.setTextSize(1, 16.0f);
        this.f191048d.setTextSize(1, 12.0f);
        int i16 = com.tencent.mm.ui.oj.C() ? 0 : 8;
        View viewFindViewById = view.findViewById(R.id.jbo);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemLocation$LocationItemHolder", "createHolder", "(Landroid/view/View;Z)Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/viewitems/ChattingItemLocation$LocationItemHolder", "createHolder", "(Landroid/view/View;Z)Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return this;
    }
}
