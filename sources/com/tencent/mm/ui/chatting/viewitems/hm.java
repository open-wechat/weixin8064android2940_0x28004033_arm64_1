package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class hm implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final nx4.c f191422d;

    /* renamed from: e, reason: collision with root package name */
    public final tw4.n4 f191423e = new em(this);

    /* renamed from: f, reason: collision with root package name */
    public final tw4.t4 f191424f = new fm(this);

    /* renamed from: g, reason: collision with root package name */
    public boolean f191425g;

    /* renamed from: h, reason: collision with root package name */
    public String f191426h;

    /* renamed from: i, reason: collision with root package name */
    public String f191427i;

    /* renamed from: m, reason: collision with root package name */
    public String f191428m;

    /* renamed from: n, reason: collision with root package name */
    public o55.r f191429n;

    public hm(nx4.c cVar) {
        this.f191422d = cVar;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$LineDataLongClickListener", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        if (((gt) view.getTag()) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemDyeingTemplate", "open menu but tag is null", null);
        } else {
            o55.r rVar = this.f191429n;
            if (rVar != null) {
                rVar.a();
                this.f191429n = null;
            }
            nx4.c cVar = this.f191422d;
            o55.r rVar2 = new o55.r(cVar.g());
            this.f191429n = rVar2;
            rVar2.C = true;
            rVar2.L = new gm(this, view);
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            this.f191429n.f(view, this.f191423e, this.f191424f, iArr[0] + ((int) (view.getWidth() / 2.0f)), iArr[1]);
            cVar.L(false);
            cVar.R(false);
            cVar.f315275w = false;
        }
        if (view.findViewById(R.id.i2h) != null) {
            view.findViewById(R.id.i2h).setBackgroundColor(view.getResources().getColor(R.color.BW_0_Alpha_0_1));
        } else if (view.findViewById(R.id.f40709d03) != null) {
            view.findViewById(R.id.f40709d03).setBackgroundColor(view.getResources().getColor(R.color.BW_0_Alpha_0_1));
        }
        ie0.a.i(true, this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$LineDataLongClickListener", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
