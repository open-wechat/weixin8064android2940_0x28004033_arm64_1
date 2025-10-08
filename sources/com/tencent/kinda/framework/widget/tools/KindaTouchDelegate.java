package com.tencent.kinda.framework.widget.tools;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class KindaTouchDelegate extends TouchDelegate {
    private boolean delegateTargeted;
    private ArrayList<DelegateInfo> delegates;
    private int slop;
    private DelegateInfo targetInfo;

    public class DelegateInfo {
        Rect bounds;
        Rect slopBounds;
        View view;

        public DelegateInfo() {
        }
    }

    public KindaTouchDelegate(Rect rect, View view) {
        super(rect, view);
        ArrayList<DelegateInfo> arrayList = new ArrayList<>();
        this.delegates = arrayList;
        this.targetInfo = null;
        arrayList.clear();
        this.slop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        addDelegate(rect, view);
    }

    public void addDelegate(Rect rect, View view) {
        DelegateInfo delegateInfo = new DelegateInfo();
        delegateInfo.view = view;
        delegateInfo.bounds = rect;
        Rect rect2 = new Rect(rect);
        delegateInfo.slopBounds = rect2;
        int i16 = this.slop;
        rect2.inset(-i16, -i16);
        for (int i17 = 0; i17 < this.delegates.size(); i17++) {
            if (this.delegates.get(i17).view == delegateInfo.view) {
                this.delegates.set(i17, delegateInfo);
                return;
            }
        }
        this.delegates.add(0, delegateInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    @Override // android.view.TouchDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            float r0 = r9.getX()
            int r0 = (int) r0
            float r1 = r9.getY()
            int r1 = (int) r1
            int r2 = r9.getActionMasked()
            r3 = 0
            r4 = 2
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L3b
            if (r2 == r6) goto L2a
            if (r2 == r4) goto L2a
            r7 = 3
            if (r2 == r7) goto L23
            r3 = 5
            if (r2 == r3) goto L2a
            r3 = 6
            if (r2 == r3) goto L2a
            r0 = r5
            goto L5f
        L23:
            boolean r0 = r8.delegateTargeted
            r8.delegateTargeted = r5
            r8.targetInfo = r3
            goto L5f
        L2a:
            boolean r2 = r8.delegateTargeted
            if (r2 == 0) goto L39
            com.tencent.kinda.framework.widget.tools.KindaTouchDelegate$DelegateInfo r3 = r8.targetInfo
            if (r3 != 0) goto L33
            return r5
        L33:
            android.graphics.Rect r3 = r3.slopBounds
            boolean r6 = r3.contains(r0, r1)
        L39:
            r0 = r2
            goto L5f
        L3b:
            r8.delegateTargeted = r5
            r8.targetInfo = r3
            java.util.ArrayList<com.tencent.kinda.framework.widget.tools.KindaTouchDelegate$DelegateInfo> r2 = r8.delegates
            java.util.Iterator r2 = r2.iterator()
        L45:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L5d
            java.lang.Object r3 = r2.next()
            com.tencent.kinda.framework.widget.tools.KindaTouchDelegate$DelegateInfo r3 = (com.tencent.kinda.framework.widget.tools.KindaTouchDelegate.DelegateInfo) r3
            android.graphics.Rect r7 = r3.bounds
            boolean r7 = r7.contains(r0, r1)
            if (r7 == 0) goto L45
            r8.targetInfo = r3
            r8.delegateTargeted = r6
        L5d:
            boolean r0 = r8.delegateTargeted
        L5f:
            if (r0 == 0) goto L92
            com.tencent.kinda.framework.widget.tools.KindaTouchDelegate$DelegateInfo r0 = r8.targetInfo
            if (r0 != 0) goto L66
            return r5
        L66:
            if (r6 == 0) goto L7e
            android.view.View r0 = r0.view
            int r0 = r0.getWidth()
            int r0 = r0 / r4
            float r0 = (float) r0
            com.tencent.kinda.framework.widget.tools.KindaTouchDelegate$DelegateInfo r1 = r8.targetInfo
            android.view.View r1 = r1.view
            int r1 = r1.getHeight()
            int r1 = r1 / r4
            float r1 = (float) r1
            r9.setLocation(r0, r1)
            goto L8a
        L7e:
            int r0 = r8.slop
            int r1 = r0 * 2
            int r1 = -r1
            float r1 = (float) r1
            int r0 = r0 * r4
            int r0 = -r0
            float r0 = (float) r0
            r9.setLocation(r1, r0)
        L8a:
            com.tencent.kinda.framework.widget.tools.KindaTouchDelegate$DelegateInfo r0 = r8.targetInfo
            android.view.View r0 = r0.view
            boolean r5 = r0.dispatchTouchEvent(r9)
        L92:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.kinda.framework.widget.tools.KindaTouchDelegate.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
