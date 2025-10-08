package com.tencent.mm.plugin.game.ui.message;

import android.content.Context;
import android.database.Cursor;
import android.database.DataSetObserver;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;

/* loaded from: classes9.dex */
public abstract class m1 extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f133139d;

    /* renamed from: e, reason: collision with root package name */
    public Cursor f133140e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f133141f;

    /* renamed from: g, reason: collision with root package name */
    public final DataSetObserver f133142g;

    public m1(Context context, Cursor cursor) {
        this.f133139d = context;
        this.f133140e = cursor;
        this.f133141f = cursor != null;
        l1 l1Var = new l1(this, null);
        this.f133142g = l1Var;
        Cursor cursor2 = this.f133140e;
        if (cursor2 != null) {
            cursor2.registerDataSetObserver(l1Var);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        Cursor cursor;
        if (!this.f133141f || (cursor = this.f133140e) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        if (!this.f133141f) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f133140e.moveToPosition(i16)) {
            w(h3Var, this.f133140e);
        } else {
            throw new IllegalStateException("couldn't move cursor to position " + i16);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public void setHasStableIds(boolean z16) {
        super.setHasStableIds(true);
    }

    public void v(Cursor cursor) {
        Cursor cursor2 = this.f133140e;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            DataSetObserver dataSetObserver = this.f133142g;
            if (cursor2 != null && dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
            this.f133140e = cursor;
            if (cursor != null) {
                if (dataSetObserver != null) {
                    cursor.registerDataSetObserver(dataSetObserver);
                }
                this.f133141f = true;
                notifyDataSetChanged();
            } else {
                this.f133141f = false;
                notifyDataSetChanged();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract void w(h3 h3Var, Cursor cursor);
}
