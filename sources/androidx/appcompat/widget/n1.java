package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* loaded from: classes12.dex */
public class n1 extends b1 {

    /* renamed from: t */
    public final int f5517t;

    /* renamed from: u */
    public final int f5518u;

    /* renamed from: v */
    public m1 f5519v;

    /* renamed from: w */
    public MenuItem f5520w;

    public n1(Context context, boolean z16) {
        super(context, z16);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f5517t = 21;
            this.f5518u = 22;
        } else {
            this.f5517t = 22;
            this.f5518u = 21;
        }
    }

    @Override // androidx.appcompat.widget.b1, android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        l0.o oVar;
        int headersCount;
        int iPointToPosition;
        int i16;
        if (this.f5519v != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                oVar = (l0.o) headerViewListAdapter.getWrappedAdapter();
            } else {
                oVar = (l0.o) adapter;
                headersCount = 0;
            }
            l0.u item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i16 = iPointToPosition - headersCount) < 0 || i16 >= oVar.getCount()) ? null : oVar.getItem(i16);
            MenuItem menuItem = this.f5520w;
            if (menuItem != item) {
                l0.r rVar = oVar.f294939d;
                if (menuItem != null) {
                    this.f5519v.a(rVar, menuItem);
                }
                this.f5520w = item;
                if (item != null) {
                    this.f5519v.b(rVar, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i16 == this.f5517t) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i16 != this.f5518u) {
            return super.onKeyDown(i16, keyEvent);
        }
        setSelection(-1);
        ((l0.o) getAdapter()).f294939d.c(false);
        return true;
    }

    public void setHoverListener(m1 m1Var) {
        this.f5519v = m1Var;
    }

    @Override // androidx.appcompat.widget.b1, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
