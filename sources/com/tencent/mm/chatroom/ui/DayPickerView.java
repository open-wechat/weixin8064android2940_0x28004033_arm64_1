package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.Collection;

/* loaded from: classes12.dex */
public class DayPickerView extends RecyclerView {
    public Context U1;
    public gm.d V1;
    public gm.a W1;
    public final TypedArray X1;
    public androidx.recyclerview.widget.t2 Y1;
    public long Z1;

    /* renamed from: a2 */
    public i1 f60800a2;

    public DayPickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public int[] getBeginDate() {
        Calendar calendar;
        gm.d dVar = this.V1;
        if (dVar == null || (calendar = dVar.f254300g) == null) {
            return null;
        }
        return new int[]{calendar.get(1), dVar.f254303m.intValue()};
    }

    public gm.a getController() {
        return this.W1;
    }

    public int[] getNowDate() {
        Calendar calendar = Calendar.getInstance();
        return new int[]{calendar.get(1), calendar.get(2)};
    }

    public gm.b getSelectedDays() {
        return this.V1.f254301h;
    }

    public TypedArray getTypedArray() {
        return this.X1;
    }

    public void setBeginDate(long j16) {
        this.Z1 = j16;
    }

    public void setScrolledCallback(i1 i1Var) {
        this.f60800a2 = i1Var;
    }

    public void setUpAdapter(Collection<km.a> collection) {
        if (this.V1 == null) {
            this.V1 = new gm.d(getContext(), this.W1, this.X1, this.Z1, collection);
        }
    }

    public DayPickerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.Z1 = -1L;
        if (isInEditMode()) {
            return;
        }
        this.X1 = context.obtainStyledAttributes(attributeSet, u4.f61553a);
        setLayoutParams(new RecyclerView.LayoutParams(-1, -1));
        setLayoutManager(new LinearLayoutManager(context));
        this.U1 = context;
        this.Y1 = new h1(this);
        setVerticalScrollBarEnabled(false);
        f(this.Y1);
        setFadingEdgeLength(0);
        setOverScrollMode(2);
    }
}
