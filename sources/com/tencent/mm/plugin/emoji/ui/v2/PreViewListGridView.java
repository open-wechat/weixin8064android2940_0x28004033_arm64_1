package com.tencent.mm.plugin.emoji.ui.v2;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.WindowManager;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.emoji.PopEmojiView;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes3.dex */
public class PreViewListGridView extends ListView {

    /* renamed from: d, reason: collision with root package name */
    public WindowManager f92834d;

    /* renamed from: e, reason: collision with root package name */
    public int f92835e;

    public PreViewListGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new q3();
        b(context);
    }

    public final void b(Context context) {
        new PopEmojiView(getContext());
        this.f92835e = context.getResources().getDimensionPixelSize(R.dimen.f37197wb);
        this.f92834d = (WindowManager) context.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2, 8, 1);
        int i16 = this.f92835e;
        layoutParams.width = i16;
        layoutParams.height = i16;
        layoutParams.gravity = 17;
        if (getResources().getConfiguration().orientation == 2) {
            this.f92834d.getDefaultDisplay().getHeight();
            this.f92834d.getDefaultDisplay().getWidth();
        } else {
            this.f92834d.getDefaultDisplay().getWidth();
            this.f92834d.getDefaultDisplay().getHeight();
        }
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setEnablePreView(boolean z16) {
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        super.setAdapter(listAdapter);
    }

    public PreViewListGridView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        new q3();
        b(context);
    }
}
