package com.tencent.mm.plugin.qqmail.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.RelativeLayout;
import bh3.e2;
import bh3.f0;
import bh3.g2;
import bh3.h0;
import bh3.h2;
import bh3.i0;
import bh3.i2;
import bh3.j2;
import bh3.k2;
import bh3.l2;
import bh3.m2;
import bh3.n2;
import bh3.q2;
import bh3.r2;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import je0.c;
import tw4.e1;
import tw4.u7;
import ug3.s;
import xg3.t;
import xg3.u;

/* loaded from: classes6.dex */
public class MailAddrsViewControl extends RelativeLayout {

    /* renamed from: p */
    public static final Pattern f145667p = Pattern.compile("[a-zA-Z0-9\\+\\.\\_\\%\\-\\+]{1,256}\\@[a-zA-Z0-9][a-zA-Z0-9\\-]{0,64}(\\.[a-zA-Z0-9][a-zA-Z0-9\\-]{0,25})+");

    /* renamed from: d */
    public boolean f145668d;

    /* renamed from: e */
    public final LinkedList f145669e;

    /* renamed from: f */
    public AutoCompleteTextView f145670f;

    /* renamed from: g */
    public q2 f145671g;

    /* renamed from: h */
    public final q3 f145672h;

    /* renamed from: i */
    public r2 f145673i;

    /* renamed from: m */
    public final GestureDetector f145674m;

    /* renamed from: n */
    public View f145675n;

    /* renamed from: o */
    public n2 f145676o;

    public MailAddrsViewControl(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f145668d = false;
        this.f145669e = new LinkedList();
        this.f145672h = new q3();
        this.f145676o = null;
        this.f145674m = new GestureDetector(context, new m2(this));
    }

    public void a() {
        MailAddrsViewControl mailAddrsViewControl = this;
        int childCount = getChildCount();
        int measuredWidth = getMeasuredWidth();
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (i16 < childCount) {
            View childAt = mailAddrsViewControl.getChildAt(i16);
            if (childAt.getVisibility() != 8 || (childAt instanceof AutoCompleteTextView)) {
                int width = childAt.getWidth();
                int height = childAt.getHeight();
                if (width == 0) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getHeight(), Integer.MIN_VALUE));
                    width = childAt.getMeasuredWidth();
                }
                AutoCompleteTextView autoCompleteTextView = mailAddrsViewControl.f145670f;
                if (autoCompleteTextView != null && i16 == childCount - 1 && !autoCompleteTextView.isFocused()) {
                    width = 0;
                }
                if (i17 + width > measuredWidth) {
                    i18 += height;
                    i17 = 0;
                }
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.setMargins(i17, i18, layoutParams.rightMargin, layoutParams.bottomMargin);
                childAt.setLayoutParams(layoutParams);
                i17 += width;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                a.d(childAt, arrayList.toArray(), "com/tencent/mm/plugin/qqmail/ui/MailAddrsViewControl", "adjust", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(childAt, "com/tencent/mm/plugin/qqmail/ui/MailAddrsViewControl", "adjust", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            i16++;
            mailAddrsViewControl = this;
        }
    }

    public void b(u uVar) {
        boolean z16;
        if (uVar == null) {
            return;
        }
        LinkedList linkedList = this.f145669e;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            } else if (((u) it.next()).f423519f.equalsIgnoreCase(uVar.f423519f)) {
                z16 = true;
                break;
            }
        }
        if (z16) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) View.inflate(getContext(), R.layout.cbf, null);
        Button button = (Button) viewGroup.findViewById(R.id.lek);
        viewGroup.removeView((View) button.getParent());
        button.setText(uVar.f423518e);
        if (this.f145668d) {
            button.setCompoundDrawables(null, null, null, null);
        }
        button.setTag("" + linkedList.size());
        View view = (View) button.getParent();
        button.setTag(uVar);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/qqmail/ui/MailAddrsViewControl", "insertMailAddr", "(Lcom/tencent/mm/plugin/qqmail/model/MailAddr;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/qqmail/ui/MailAddrsViewControl", "insertMailAddr", "(Lcom/tencent/mm/plugin/qqmail/model/MailAddr;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setTag(uVar);
        addView(view, linkedList.size());
        linkedList.add(uVar);
        this.f145672h.postDelayed(new g2(this, button), 100L);
    }

    public void c(List list, boolean z16) {
        if (list == null || list.size() == 0) {
            return;
        }
        if (z16) {
            removeAllViews();
            this.f145669e.clear();
            a();
            invalidate();
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b((u) it.next());
        }
    }

    public boolean d() {
        String strTrim = this.f145670f.getEditableText().toString().trim();
        return !x8.K0(strTrim) && f145667p.matcher(strTrim).matches();
    }

    public final void e(String str, boolean z16) {
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return;
        }
        ArrayList arrayList = (ArrayList) ((s) ((t) n0.c(t.class))).aa().f423474b.e(strTrim);
        if (arrayList.size() > 0) {
            b((u) arrayList.get(0));
            this.f145670f.setText("");
            return;
        }
        if (f145667p.matcher(strTrim).matches()) {
            u uVar = new u();
            uVar.f423518e = strTrim;
            uVar.f423519f = strTrim;
            uVar.f423520g = 0;
            b(uVar);
            this.f145670f.setText("");
            return;
        }
        if (!z16) {
            n2 n2Var = this.f145676o;
            if (n2Var != null) {
                i0 i0Var = (i0) n2Var;
                ComposeUI composeUI = i0Var.f16021a;
                e1.t(composeUI.getContext(), composeUI.getString(R.string.hkd), "", new f0(i0Var, this), new h0(i0Var, this));
                return;
            }
            return;
        }
        n2 n2Var2 = this.f145676o;
        if (n2Var2 != null) {
            ComposeUI composeUI2 = ((i0) n2Var2).f16021a;
            u7.o(composeUI2, composeUI2.getString(R.string.hkd), 1500L);
        } else {
            co.a.makeText(getContext(), R.string.hkd, 2000).show();
        }
        this.f145670f.setText(strTrim);
        this.f145670f.setSelection(strTrim.length());
    }

    public void f(u uVar) {
        int i16 = 0;
        while (true) {
            LinkedList linkedList = this.f145669e;
            if (i16 >= linkedList.size()) {
                return;
            }
            if (uVar.f423519f.equalsIgnoreCase(((u) linkedList.get(i16)).f423519f)) {
                removeViewAt(i16);
                linkedList.remove(i16);
                a();
                invalidate();
                return;
            }
            i16++;
        }
    }

    public boolean g(boolean z16) {
        LinkedList linkedList = this.f145669e;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            if (!f145667p.matcher(((u) it.next()).f423519f).matches()) {
                return false;
            }
        }
        return !z16 || linkedList.size() > 0;
    }

    public String getAddrsString() {
        int i16 = 0;
        if (d()) {
            e(this.f145670f.getEditableText().toString(), false);
        }
        String str = "";
        while (true) {
            LinkedList linkedList = this.f145669e;
            if (i16 >= linkedList.size()) {
                return str;
            }
            u uVar = (u) linkedList.get(i16);
            if (i16 != 0) {
                str = str + ",";
            }
            str = str + uVar.f423519f;
            i16++;
        }
    }

    public String[] getMailAddrStringArray() {
        LinkedList linkedList = this.f145669e;
        String[] strArr = new String[linkedList.size()];
        for (int i16 = 0; i16 < linkedList.size(); i16++) {
            u uVar = (u) linkedList.get(i16);
            strArr[i16] = uVar.f423518e + " " + uVar.f423519f;
        }
        return strArr;
    }

    public LinkedList<u> getMailAddrs() {
        return this.f145669e;
    }

    public int getSize() {
        return this.f145669e.size();
    }

    public void setAddrsAdapter(q2 q2Var) {
        AutoCompleteTextView autoCompleteTextView = this.f145670f;
        if (autoCompleteTextView == null || q2Var == null) {
            return;
        }
        this.f145671g = q2Var;
        autoCompleteTextView.setAdapter(q2Var);
    }

    public void setEditable(boolean z16) {
        AutoCompleteTextView autoCompleteTextView;
        this.f145668d = z16;
        if (!z16 || this.f145670f != null) {
            if (z16 || (autoCompleteTextView = this.f145670f) == null) {
                return;
            }
            autoCompleteTextView.setVisibility(8);
            return;
        }
        int i16 = 0;
        while (true) {
            if (i16 >= getChildCount()) {
                break;
            }
            View childAt = getChildAt(i16);
            if (childAt instanceof AutoCompleteTextView) {
                this.f145670f = (AutoCompleteTextView) childAt;
                break;
            }
            if (childAt instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) childAt;
                for (int i17 = 0; i17 < viewGroup.getChildCount(); i17++) {
                    View childAt2 = viewGroup.getChildAt(i17);
                    if (childAt2 instanceof AutoCompleteTextView) {
                        this.f145670f = (AutoCompleteTextView) childAt2;
                    }
                }
            }
            if (this.f145670f != null) {
                break;
            } else {
                i16++;
            }
        }
        AutoCompleteTextView autoCompleteTextView2 = this.f145670f;
        if (autoCompleteTextView2 != null) {
            autoCompleteTextView2.setDropDownBackgroundResource(R.drawable.blu);
            setOnClickListener(new e2(this));
            this.f145670f.setOnItemClickListener(new h2(this));
            this.f145670f.setOnEditorActionListener(new i2(this));
            this.f145670f.setOnKeyListener(new j2(this));
            this.f145670f.addTextChangedListener(new k2(this));
            this.f145670f.setOnFocusChangeListener(new l2(this));
        }
    }

    public void setInvalidMailAddrListener(n2 n2Var) {
        this.f145676o = n2Var;
    }

    public void setMailAdds(List<u> list) {
        LinkedList linkedList;
        if (list == null) {
            return;
        }
        int i16 = 0;
        while (true) {
            linkedList = this.f145669e;
            if (i16 >= linkedList.size()) {
                break;
            }
            u uVar = (u) linkedList.get(i16);
            int i17 = 0;
            while (i17 < list.size()) {
                if (uVar.f423519f.equalsIgnoreCase(list.get(i17).f423519f)) {
                    break;
                } else {
                    i17++;
                }
            }
            if (i17 == list.size()) {
                f(uVar);
            }
            i16++;
        }
        for (int i18 = 0; i18 < list.size(); i18++) {
            u uVar2 = list.get(i18);
            int i19 = 0;
            while (i19 < linkedList.size()) {
                if (uVar2.f423519f.equalsIgnoreCase(((u) linkedList.get(i19)).f423519f)) {
                    break;
                } else {
                    i19++;
                }
            }
            if (i19 == linkedList.size()) {
                b(uVar2);
            }
        }
    }

    public void setOnActionListener(r2 r2Var) {
        this.f145673i = r2Var;
    }
}
