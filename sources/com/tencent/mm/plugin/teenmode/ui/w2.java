package com.tencent.mm.plugin.teenmode.ui;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.qq2;
import wq4.rq2;
import wq4.sq2;

/* loaded from: classes.dex */
public final class w2 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public int f163268d;

    /* renamed from: e, reason: collision with root package name */
    public int f163269e;

    /* renamed from: f, reason: collision with root package name */
    public long f163270f;

    /* renamed from: g, reason: collision with root package name */
    public int f163271g;

    /* renamed from: h, reason: collision with root package name */
    public qq2 f163272h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f163271g = -1;
        this.f163272h = new qq2();
    }

    public final void B3() {
        rq2 rq2Var;
        rq2 rq2Var2;
        String string;
        String string2;
        TextView textView = (TextView) getActivity().findViewById(R.id.nzn);
        TextView textView2 = (TextView) getActivity().findViewById(R.id.o0l);
        if (this.f163268d > 0 && this.f163269e >= 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(5, 1);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.set(5, 1);
            calendar2.set(1, this.f163268d);
            calendar2.set(2, this.f163269e);
            int i16 = calendar.get(1) - calendar2.get(1);
            int i17 = calendar.get(2) - calendar2.get(2);
            if (i16 >= 0 && i16 < 100) {
                this.f163271g = i16;
                if (i17 < 0) {
                    this.f163271g = Math.max(i16 - 1, 0);
                }
            } else if (i16 == 100 && i17 < 0) {
                this.f163271g = Math.max(i16 - 1, 0);
            }
        }
        int i18 = this.f163271g;
        String str = "";
        if (i18 > 0) {
            textView.setText(i18 >= 18 ? getActivity().getString(R.string.js9) : getActivity().getString(R.string.js8, Integer.valueOf(this.f163271g)));
        } else if (i18 == 0) {
            textView.setText(R.string.js_);
        } else {
            textView.setText("");
        }
        int i19 = this.f163271g;
        if (i19 < 0) {
            i19 = 10;
        }
        if (i19 < 0 || this.f163272h.getList(2).size() <= 0) {
            textView2.setText(R.string.js6);
            return;
        }
        Iterator it = this.f163272h.getList(2).iterator();
        while (true) {
            if (!it.hasNext()) {
                rq2Var = null;
                break;
            }
            rq2Var = (rq2) it.next();
            if (i19 >= rq2Var.getInteger(0) && i19 <= rq2Var.getInteger(1)) {
                break;
            }
        }
        if (rq2Var == null) {
            LinkedList list = this.f163272h.getList(2);
            kotlin.jvm.internal.o.f(list, "getVisible_info(...)");
            rq2Var2 = (rq2) ph5.n0.X(list);
        } else {
            rq2Var2 = rq2Var;
        }
        if (rq2Var2 != null) {
            if (this.f163270f == 0) {
                textView2.setText(R.string.js6);
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it5 = rq2Var2.getList(2).iterator();
                while (it5.hasNext()) {
                    sq2 sq2Var = (sq2) it5.next();
                    if ((this.f163270f & sq2Var.getLong(0)) > 0) {
                        arrayList.add(sq2Var);
                    }
                }
                if (arrayList.size() == 0) {
                    textView2.setText(R.string.js6);
                } else if (arrayList.size() == 1) {
                    sq2 sq2Var2 = (sq2) ph5.n0.X(arrayList);
                    if (sq2Var2 != null && (string2 = sq2Var2.getString(1)) != null) {
                        str = string2;
                    }
                    textView2.setText(str);
                } else {
                    AppCompatActivity activity = getActivity();
                    Object[] objArr = new Object[2];
                    sq2 sq2Var3 = (sq2) ph5.n0.X(arrayList);
                    if (sq2Var3 != null && (string = sq2Var3.getString(1)) != null) {
                        str = string;
                    }
                    objArr[0] = str;
                    objArr[1] = Integer.valueOf(arrayList.size());
                    textView2.setText(activity.getString(R.string.js7, objArr));
                }
            }
        }
        if (rq2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderTeenModeContentManageUIC", "updateSelectedContentText: can not find visible info of this age=%d, info size=%d", Integer.valueOf(this.f163271g), Integer.valueOf(this.f163272h.getList(2).size()));
        }
    }
}
