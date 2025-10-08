package com.tencent.mm.plugin.label.ui.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MMTagPanel;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.tools.q3;
import is4.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import je0.c;
import lq1.v;
import tw4.b7;
import tz2.w;
import tz2.x;
import tz2.y;
import tz2.z;

/* loaded from: classes.dex */
public class MMLabelPanel extends MMTagPanel {
    public Context M;
    public boolean N;
    public boolean P;
    public b7 Q;
    public b7 R;
    public z S;
    public z T;
    public int U;
    public String V;

    public MMLabelPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.N = false;
        this.P = false;
        this.U = 0;
        this.V = null;
        y(context);
    }

    @Override // com.tencent.mm.ui.base.MMTagPanel
    public String c(EditText editText, Editable editable, String str, TextWatcher textWatcher) {
        int iC;
        editText.removeTextChangedListener(textWatcher);
        if (this.G > 0) {
            if (editable != null) {
                String string = editable.toString();
                if (!x8.K0(string)) {
                    int iF = q3.f(string);
                    q3.d(this.G, string);
                    int i16 = this.G;
                    if (iF > i16 && (iC = q3.c(i16, string)) > 0 && iC < this.G && iC < string.length()) {
                        editText.setText(string.substring(0, iC + 1));
                        editText.setSelection(editText.getText().length());
                    }
                }
            }
            str = editText.getText() != null ? editText.getText().toString() : "";
        }
        editText.addTextChangedListener(textWatcher);
        return str;
    }

    @Override // com.tencent.mm.ui.base.MMTagPanel
    public void d(String str, boolean z16) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.Label.MMLabelPanel", "addTag, want to add tag, but it is null or empty", null);
            return;
        }
        String strTrim = str.trim();
        p(strTrim);
        LinkedList linkedList = this.A;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            if (strTrim.equals(((b7) it.next()).f367583a)) {
                m2.s("MicroMsg.Label.MMLabelPanel", "addTag, want to add tag %s, but it exsited!", strTrim);
                return;
            }
        }
        b7 b7VarI = i();
        t(b7VarI, strTrim, z16);
        if (this.f185984n) {
            addView(b7VarI.f367584b, getChildCount() - 1);
        } else {
            addView(b7VarI.f367584b);
        }
        linkedList.add(b7VarI);
        h();
    }

    @Override // com.tencent.mm.ui.base.MMTagPanel
    public int getEditViewLayoutId() {
        return R.layout.byp;
    }

    @Override // com.tencent.mm.ui.base.MMTagPanel
    public ArrayList<String> getSelectTagList() {
        TextView textView;
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator it = this.A.iterator();
        while (it.hasNext()) {
            b7 b7Var = (b7) it.next();
            if (b7Var != null && b7Var != this.R && b7Var != this.Q && !x8.K0(b7Var.f367583a) && (textView = b7Var.f367584b) != null && ((Integer) textView.getTag()).intValue() == 1) {
                arrayList.add(b7Var.f367583a);
            }
        }
        return arrayList;
    }

    public ArrayList<String> getTagListWithIcon() {
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator it = this.A.iterator();
        while (it.hasNext()) {
            b7 b7Var = (b7) it.next();
            if (!x8.K0(b7Var.f367583a) && b7Var != this.R && b7Var != this.Q) {
                arrayList.add(b7Var.f367583a);
            }
        }
        return arrayList;
    }

    @Override // com.tencent.mm.ui.base.MMTagPanel
    public TextView j() {
        TextView textViewJ = super.j();
        textViewJ.setPadding(a.a(this.M, 12.0f), a.a(this.M, 5.0f), a.a(this.M, 12.0f), a.a(this.M, 6.0f));
        textViewJ.setGravity(17);
        textViewJ.setMinHeight(a.a(this.M, 32.0f));
        textViewJ.setTextSize(0, a.f(this.M, R.dimen.a84));
        return textViewJ;
    }

    @Override // com.tencent.mm.ui.base.MMTagPanel
    public void m() {
        getTagCount();
    }

    @Override // com.tencent.mm.ui.base.MMTagPanel
    public void r(Collection collection, List list) {
        boolean z16;
        View view;
        e();
        if (this.f185984n) {
            addView(this.E);
        }
        if (list == null) {
            if (this.P) {
                m2.j("MicroMsg.Label.MMLabelPanel", "setTagListByTagName, tags is null, needNewLebal.", null);
                addView(this.R.f367585c);
                return;
            }
            return;
        }
        Iterator it = list.iterator();
        while (true) {
            boolean zContains = false;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            if (collection != null) {
                zContains = collection.contains(str);
            }
            d(str, zContains);
        }
        if (this.P) {
            m2.j("MicroMsg.Label.MMLabelPanel", "setTagListByTagName, needNewLebal.", null);
            addView(this.R.f367585c);
        }
        if (this.N) {
            m2.j("MicroMsg.Label.MMLabelPanel", "setTagListByTagName, needGotoMorePage.", null);
            addView(this.Q.f367585c);
        }
        Iterator it5 = this.A.iterator();
        while (true) {
            if (!it5.hasNext()) {
                z16 = false;
                break;
            }
            b7 b7Var = (b7) it5.next();
            if (b7Var != this.Q && b7Var != this.R) {
                z16 = true;
                break;
            }
        }
        if (!this.N || (view = this.Q.f367585c) == null) {
            return;
        }
        if (z16) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/label/ui/widget/MMLabelPanel", "checkMoreViewShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/label/ui/widget/MMLabelPanel", "checkMoreViewShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        m2.j("MicroMsg.Label.MMLabelPanel", "setTagListByTagName, tags.isEmpty.", null);
        View view2 = this.Q.f367585c;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/label/ui/widget/MMLabelPanel", "checkMoreViewShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/label/ui/widget/MMLabelPanel", "checkMoreViewShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void setClickDetailCallBack(z zVar) {
        this.S = zVar;
    }

    public void setClickNewLebalCallBack(z zVar) {
        this.T = zVar;
    }

    public void setMaxLineSize(int i16) {
    }

    public void setNeedAddLastItemToMove(boolean z16) {
        this.N = z16;
    }

    public void setNeedNewLebal(boolean z16) {
        this.P = z16;
    }

    public void v(String str, String str2, String str3, int i16) {
        Iterator it = this.A.iterator();
        while (it.hasNext()) {
            b7 b7Var = (b7) it.next();
            ((kq1.a) ((v) n0.c(v.class))).Wc(b7Var.f367584b);
            ((kq1.a) ((v) n0.c(v.class))).pe(b7Var.f367584b, "list_tag_item");
            ((kq1.a) ((v) n0.c(v.class))).Wd(b7Var.f367584b, "note_sid", str);
            ((kq1.a) ((v) n0.c(v.class))).Wd(b7Var.f367584b, "add_username", str2);
            ((kq1.a) ((v) n0.c(v.class))).Wd(b7Var.f367584b, "list_tag_type", str3);
            ((kq1.a) ((v) n0.c(v.class))).da(b7Var.f367584b, new w(this, b7Var));
            ((kq1.a) ((v) n0.c(v.class))).ae(b7Var.f367584b, 8, i16);
        }
    }

    public void w(String str, boolean z16, int i16) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.Label.MMLabelPanel", "addTag2, want to add tag, but it is null or empty", null);
            return;
        }
        String strTrim = str.trim();
        p(strTrim);
        LinkedList linkedList = this.A;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            if (strTrim.equals(((b7) it.next()).f367583a)) {
                m2.s("MicroMsg.Label.MMLabelPanel", "addTag2,want to add tag %s, but it exsited!", strTrim);
                return;
            }
        }
        b7 b7VarI = i();
        t(b7VarI, strTrim, z16);
        addView(b7VarI.f367584b, i16);
        linkedList.add(b7VarI);
        h();
    }

    public void x() {
        View viewInflate;
        this.R = i();
        if (this.U != 0) {
            viewInflate = LayoutInflater.from(getContext()).inflate(this.U, (ViewGroup) null);
            if (this.V != null) {
                ((TextView) viewInflate.findViewById(R.id.k70)).setText(this.V);
            }
        } else {
            viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.a2a, (ViewGroup) null);
            ((ImageView) viewInflate.findViewById(R.id.k6z)).setImageDrawable(gk.e(this.M, R.raw.icons_filled_add, a.d(getContext(), R.color.BW_70)));
        }
        viewInflate.setOnClickListener(new y(this));
        this.R.f367585c = viewInflate;
        this.Q.f367584b.setText("");
    }

    public final void y(Context context) {
        this.M = context;
        this.Q = i();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.a2b, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.gt5);
        viewInflate.setOnClickListener(new x(this));
        if (this.Q != null) {
            imageView.setImageDrawable(gk.e(this.M, R.raw.icons_outlined_more, a.d(getContext(), R.color.BW_70)));
        }
        this.Q.f367584b.setText("");
        this.Q.f367585c = viewInflate;
        x();
        setTagNormalBG(R.drawable.b31);
        setTagSelectedBG(R.drawable.b32);
        setTagNormalTextColorRes(R.color.FG_2);
        setTagSelectedTextColorRes(R.color.j9);
        setHintTextSize(a.f(context, R.dimen.a84));
    }

    public MMLabelPanel(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.N = false;
        this.P = false;
        this.U = 0;
        this.V = null;
        y(context);
    }
}
