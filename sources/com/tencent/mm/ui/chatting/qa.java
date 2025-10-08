package com.tencent.mm.ui.chatting;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.viewitems.gt;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class qa implements View.OnHoverListener {

    /* renamed from: d, reason: collision with root package name */
    public final ra f190068d;

    public qa(ra raVar) {
        this.f190068d = raVar;
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/OnHoverCompatibleHelper$CompatibleOnHoverListener", "android/view/View$OnHoverListener", "onHover", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        boolean z16 = false;
        ra raVar = this.f190068d;
        if (raVar == null) {
            ie0.a.i(false, this, "com/tencent/mm/ui/chatting/OnHoverCompatibleHelper$CompatibleOnHoverListener", "android/view/View$OnHoverListener", "onHover", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        f5 f5Var = (f5) raVar;
        Object tag = view.getTag();
        if (tag == null || !(tag instanceof gt)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAvatarOnHoverHelper", "The Tag of the View is not a instance of ItemDataTag or is null.", null);
        } else {
            gt gtVar = (gt) view.getTag();
            String str = gtVar.f191144b;
            String strS = nt0.w1.s();
            if ((com.tencent.mm.sdk.platformtools.x8.K0(strS) || strS.equals(str)) ? false : true) {
                Context context = view.getContext();
                if (f5Var.f188523d == null) {
                    Resources resources = context.getResources();
                    f5Var.f188527h = (int) (resources.getDimension(R.dimen.f36698i0) + (resources.getDimension(R.dimen.f36380f) * 2.0f));
                    View viewInflate = View.inflate(context, R.layout.f44566tw, null);
                    f5Var.f188524e = viewInflate;
                    f5Var.f188525f = viewInflate.findViewById(R.id.oxp);
                    View viewFindViewById = f5Var.f188524e.findViewById(R.id.a6n);
                    f5Var.f188526g = viewFindViewById;
                    viewFindViewById.setOnClickListener(f5Var);
                    f5Var.f188525f.setOnClickListener(f5Var);
                    View view2 = f5Var.f188526g;
                    View.OnTouchListener onTouchListener = f5Var.f188533q;
                    view2.setOnTouchListener(onTouchListener);
                    f5Var.f188525f.setOnTouchListener(onTouchListener);
                    tw4.d5 d5Var = new tw4.d5(f5Var.f188524e, -2, f5Var.f188527h, false);
                    f5Var.f188523d = d5Var;
                    d5Var.setOutsideTouchable(true);
                    Rect rect = new Rect();
                    if (context instanceof Activity) {
                        ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
                    }
                    f5Var.f188530n = rect.top;
                    DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                    if (displayMetrics.widthPixels > displayMetrics.heightPixels) {
                        f5Var.f188528i = context.getResources().getDimensionPixelSize(R.dimen.f36437ax);
                    } else {
                        f5Var.f188528i = context.getResources().getDimensionPixelSize(R.dimen.f36438ay);
                    }
                    f5Var.f188523d.setBackgroundDrawable(new ColorDrawable(16777215));
                    f5Var.f188536t = new com.tencent.mm.sdk.platformtools.e4(Looper.getMainLooper(), f5Var.f188537u, false);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAvatarOnHoverHelper", "Create a new PopupWindow.", null);
                }
                tw4.d5 d5Var2 = f5Var.f188523d;
                int action = motionEvent.getAction();
                if (action == 9) {
                    f5Var.f188534r = view;
                    view.setOnTouchListener(f5Var);
                    if (d5Var2.isShowing()) {
                        d5Var2.dismiss();
                    }
                    if (!f5Var.f188531o) {
                        f5Var.f188526g.setTag(gtVar);
                        f5Var.f188525f.setTag(gtVar);
                        View view3 = f5Var.f188526g;
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList2.add(0);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/ui/chatting/ChattingItemAvatarOnHoverHelper$OnHoverMotionEventCallback", "onMotionStrike", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view3, "com/tencent/mm/ui/chatting/ChattingItemAvatarOnHoverHelper$OnHoverMotionEventCallback", "onMotionStrike", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        View view4 = f5Var.f188525f;
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(8);
                        Collections.reverse(arrayList3);
                        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/ui/chatting/ChattingItemAvatarOnHoverHelper$OnHoverMotionEventCallback", "onMotionStrike", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(view4, "com/tencent/mm/ui/chatting/ChattingItemAvatarOnHoverHelper$OnHoverMotionEventCallback", "onMotionStrike", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        int[] iArr = new int[2];
                        view.getLocationInWindow(iArr);
                        int i16 = iArr[1];
                        view.getWidth();
                        int height = view.getHeight();
                        f5Var.f188529m = 0;
                        int i17 = f5Var.f188530n + f5Var.f188528i;
                        int i18 = f5Var.f188527h;
                        if (i16 > i17 + i18) {
                            f5Var.f188529m = ((-height) - i18) - 0;
                        }
                        if (f5Var.f188529m >= 0) {
                            f5Var.f188524e.setBackgroundResource(R.drawable.c0_);
                        } else {
                            f5Var.f188524e.setBackgroundResource(R.drawable.c0a);
                        }
                        com.tencent.mm.sdk.platformtools.e4 e4Var = f5Var.f188536t;
                        long j16 = f5Var.f188535s;
                        e4Var.c(j16, j16);
                    }
                } else if (action == 10) {
                    f5Var.f188531o = false;
                    f5Var.f188534r = null;
                }
                z16 = true;
            }
        }
        ie0.a.i(z16, this, "com/tencent/mm/ui/chatting/OnHoverCompatibleHelper$CompatibleOnHoverListener", "android/view/View$OnHoverListener", "onHover", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return z16;
    }
}
