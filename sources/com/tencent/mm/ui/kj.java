package com.tencent.mm.ui;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class kj extends TouchDelegate {

    /* renamed from: c, reason: collision with root package name */
    public static final Rect f195886c = new Rect();

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f195887a;

    /* renamed from: b, reason: collision with root package name */
    public lj f195888b;

    public kj(View view) {
        super(f195886c, view);
    }

    public void a(lj ljVar) {
        if (this.f195887a == null) {
            this.f195887a = new ArrayList();
        }
        this.f195887a.add(ljVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
    
        if (r2 != 3) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00dd  */
    @Override // android.view.TouchDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.kj.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
