package com.tencent.mm.view.popview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import bq.c0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gif.MMGIFException;
import com.tencent.mm.plugin.gif.u;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.smiley.d1;
import com.tencent.mm.smiley.g;
import com.tencent.mm.ui.lk;
import com.tencent.mm.vfs.w6;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import sp.c;
import sp.r;
import sp.s;
import wk5.n0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/view/popview/SmileyPopView;", "Lcom/tencent/mm/view/popview/AbstractPopView;", "Lbq/c0;", "item", "Loh5/f0;", "setSmileyItem", "Landroid/view/WindowManager$LayoutParams;", "getWindowLayoutParams", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-emojisdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SmileyPopView extends AbstractPopView {

    /* renamed from: f */
    public final View f200340f;

    /* renamed from: g */
    public final ImageView f200341g;

    /* renamed from: h */
    public final TextView f200342h;

    /* renamed from: i */
    public u f200343i;

    /* renamed from: m */
    public final int f200344m;

    /* renamed from: n */
    public final WindowManager.LayoutParams f200345n;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SmileyPopView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.view.popview.AbstractPopView
    public void d(View anchor) {
        o.g(anchor, "anchor");
        c(anchor.getContext());
        anchor.setPressed(false);
        anchor.setSelected(false);
        int[] iArr = new int[2];
        anchor.getLocationOnScreen(iArr);
        int i16 = getResources().getDisplayMetrics().widthPixels;
        int measuredWidth = iArr[0] + (anchor.getMeasuredWidth() / 2);
        WindowManager.LayoutParams layoutParams = this.f200345n;
        int i17 = (layoutParams.width - this.f200344m) / 2;
        layoutParams.y = ((iArr[1] - layoutParams.height) + anchor.getMeasuredHeight()) - this.f200321e;
        int i18 = layoutParams.width;
        int i19 = i18 / 2;
        View view = this.f200340f;
        if (measuredWidth < i19) {
            o.d(view);
            view.setBackground(lk.d(getContext(), R.attr.f5));
            layoutParams.x = (measuredWidth + i17) - (i16 / 2);
        } else if ((i18 / 2) + measuredWidth > i16) {
            o.d(view);
            view.setBackground(lk.d(getContext(), R.attr.f6));
            layoutParams.x = (measuredWidth - i17) - (i16 / 2);
        } else {
            o.d(view);
            view.setBackground(lk.d(getContext(), R.attr.f4));
            layoutParams.x = measuredWidth - (i16 / 2);
        }
    }

    @Override // com.tencent.mm.view.popview.AbstractPopView
    /* renamed from: getWindowLayoutParams, reason: from getter */
    public WindowManager.LayoutParams getF200345n() {
        return this.f200345n;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16) {
            return;
        }
        a();
    }

    public final void setSmileyItem(c0 item) {
        Object next;
        String str;
        o.g(item, "item");
        d1 d1VarB = d1.b();
        String str2 = item.f17319a;
        String strD = d1VarB.d(str2);
        String strC = g.b().c(strD);
        m2.j("MicroMsg.SmileyPopView", "pop smiley %s, %s, %s", str2, strD, strC);
        o.d(strC);
        int I = n0.I(strC, "[", 0, false, 6, null);
        int I2 = n0.I(strC, "]", 0, false, 6, null);
        if (I2 == -1) {
            I2 = strC.length();
        }
        String strSubstring = strC.substring(I + 1, I2);
        o.f(strSubstring, "substring(...)");
        TextView textView = this.f200342h;
        if (textView != null) {
            textView.setText(strSubstring);
        }
        r rVar = s.f357820a;
        Iterator it = s.f357824e.f357782c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (o.b(((c) next).f357776b, str2)) {
                    break;
                }
            }
        }
        c cVar = (c) next;
        if (cVar == null) {
            str = null;
        } else {
            str = lq.s.f299225a.b() + cVar.f357777c;
        }
        u uVar = this.f200343i;
        if (uVar != null) {
            uVar.b();
        }
        this.f200343i = null;
        boolean zK = w6.k(str);
        ImageView imageView = this.f200341g;
        if (zK) {
            try {
                this.f200343i = new u(w6.O(str, 0, -1));
            } catch (Exception e16) {
                if (e16 instanceof MMGIFException) {
                    g0.INSTANCE.y(711, 22);
                }
            }
            if (imageView != null) {
                imageView.setImageDrawable(this.f200343i);
            }
            u uVar2 = this.f200343i;
            if (uVar2 != null) {
                uVar2.d();
                return;
            }
            return;
        }
        if (imageView != null) {
            imageView.setImageDrawable(d1.b().c(str2));
        }
        StringBuilder sb6 = new StringBuilder("setSmileyItem: ");
        sb6.append(str2);
        sb6.append(", ");
        r rVar2 = s.f357820a;
        sb6.append(s.f357824e.f357782c.size());
        m2.j("MicroMsg.SmileyPopView", sb6.toString(), null);
        if (cVar != null) {
            rVar2.a();
        }
    }

    public /* synthetic */ SmileyPopView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmileyPopView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        View.inflate(context, R.layout.a79, this);
        this.f200340f = findViewById(R.id.n11);
        this.f200341g = (ImageView) findViewById(R.id.dd5);
        this.f200342h = (TextView) findViewById(R.id.dd4);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(2, CdnLogic.kGroupNoticeCDNAppType, 1);
        this.f200345n = layoutParams;
        this.f200344m = getResources().getDimensionPixelOffset(R.dimen.a_9);
        layoutParams.width = context.getResources().getDimensionPixelSize(R.dimen.a_8);
        layoutParams.height = context.getResources().getDimensionPixelSize(R.dimen.a_6);
        layoutParams.gravity = 49;
    }
}
