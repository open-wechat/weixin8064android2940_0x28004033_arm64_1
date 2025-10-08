package com.tencent.mm.ui.chatting;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.chatting.viewitems.gt;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class f5 implements ra, View.OnClickListener, View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public tw4.d5 f188523d;

    /* renamed from: e, reason: collision with root package name */
    public View f188524e;

    /* renamed from: f, reason: collision with root package name */
    public View f188525f;

    /* renamed from: g, reason: collision with root package name */
    public View f188526g;

    /* renamed from: h, reason: collision with root package name */
    public int f188527h;

    /* renamed from: i, reason: collision with root package name */
    public int f188528i;

    /* renamed from: m, reason: collision with root package name */
    public int f188529m;

    /* renamed from: n, reason: collision with root package name */
    public int f188530n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f188531o;

    /* renamed from: r, reason: collision with root package name */
    public View f188534r;

    /* renamed from: t, reason: collision with root package name */
    public com.tencent.mm.sdk.platformtools.e4 f188536t;

    /* renamed from: p, reason: collision with root package name */
    public final c5 f188532p = new c5();

    /* renamed from: q, reason: collision with root package name */
    public final View.OnTouchListener f188533q = new d5(this);

    /* renamed from: s, reason: collision with root package name */
    public final int f188535s = 300;

    /* renamed from: u, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.d4 f188537u = new e5(this);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChattingItemAvatarOnHoverHelper$OnHoverMotionEventCallback", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        gt gtVar = (gt) view.getTag();
        if (view == this.f188526g) {
            g5.a(view.getContext(), gtVar.f191144b, 3, 2);
        } else {
            g5.a(view.getContext(), gtVar.f191144b, 2, 1);
        }
        tw4.d5 d5Var = this.f188523d;
        if (d5Var != null) {
            d5Var.dismiss();
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingItemAvatarOnHoverHelper$OnHoverMotionEventCallback", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChattingItemAvatarOnHoverHelper$OnHoverMotionEventCallback", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 3) {
            }
            ie0.a.i(false, this, "com/tencent/mm/ui/chatting/ChattingItemAvatarOnHoverHelper$OnHoverMotionEventCallback", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        this.f188531o = true;
        tw4.d5 d5Var = this.f188523d;
        if (d5Var != null) {
            d5Var.dismiss();
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/chatting/ChattingItemAvatarOnHoverHelper$OnHoverMotionEventCallback", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
