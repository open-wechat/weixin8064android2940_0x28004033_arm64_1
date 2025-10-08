package com.tencent.mm.ui.widget.listview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ExpandableListAdapter;
import android.widget.ExpandableListView;
import n55.d;
import n55.g;

/* loaded from: classes10.dex */
public class AnimatedExpandableListView extends ExpandableListView {

    /* renamed from: d, reason: collision with root package name */
    public d f198735d;

    public AnimatedExpandableListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getAnimationDuration() {
        return 150;
    }

    public boolean c(int i16) {
        int flatListPosition = getFlatListPosition(ExpandableListView.getPackedPositionForGroup(i16));
        if (flatListPosition != -1) {
            int firstVisiblePosition = flatListPosition - getFirstVisiblePosition();
            if (firstVisiblePosition < 0 || firstVisiblePosition >= getChildCount()) {
                return collapseGroup(i16);
            }
            if (getChildAt(firstVisiblePosition).getBottom() >= getBottom()) {
                return collapseGroup(i16);
            }
        }
        long expandableListPosition = getExpandableListPosition(getFirstVisiblePosition());
        int packedPositionChild = ExpandableListView.getPackedPositionChild(expandableListPosition);
        int packedPositionGroup = ExpandableListView.getPackedPositionGroup(expandableListPosition);
        if (packedPositionChild == -1 || packedPositionGroup != i16) {
            packedPositionChild = 0;
        }
        d dVar = this.f198735d;
        int i17 = d.f309042c;
        g gVarA = dVar.a(i16);
        gVarA.f309053a = true;
        gVarA.f309055c = packedPositionChild;
        gVarA.f309054b = false;
        this.f198735d.notifyDataSetChanged();
        return isGroupExpanded(i16);
    }

    public boolean d(int i16) {
        int firstVisiblePosition;
        int flatListPosition = getFlatListPosition(ExpandableListView.getPackedPositionForGroup(i16));
        if (flatListPosition != -1 && (firstVisiblePosition = flatListPosition - getFirstVisiblePosition()) < getChildCount() && getChildAt(firstVisiblePosition).getBottom() >= getBottom()) {
            this.f198735d.a(i16).f309056d = -1;
            return expandGroup(i16);
        }
        d dVar = this.f198735d;
        int i17 = d.f309042c;
        g gVarA = dVar.a(i16);
        gVarA.f309053a = true;
        gVarA.f309055c = 0;
        gVarA.f309054b = true;
        return expandGroup(i16);
    }

    @Override // android.widget.ExpandableListView
    public void setAdapter(ExpandableListAdapter expandableListAdapter) {
        super.setAdapter(expandableListAdapter);
        if (expandableListAdapter instanceof d) {
            d dVar = (d) expandableListAdapter;
            this.f198735d = dVar;
            dVar.f309044b = this;
        } else {
            throw new ClassCastException(expandableListAdapter.toString() + " must implement AnimatedExpandableListAdapter");
        }
    }

    public AnimatedExpandableListView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
