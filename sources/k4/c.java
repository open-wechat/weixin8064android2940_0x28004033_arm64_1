package k4;

import android.content.Context;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;

/* loaded from: classes12.dex */
public abstract class c extends BaseAdapter implements Filterable, d {

    /* renamed from: d, reason: collision with root package name */
    public boolean f286090d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f286091e;

    /* renamed from: f, reason: collision with root package name */
    public Cursor f286092f;

    /* renamed from: g, reason: collision with root package name */
    public Context f286093g;

    /* renamed from: h, reason: collision with root package name */
    public int f286094h;

    /* renamed from: i, reason: collision with root package name */
    public a f286095i;

    /* renamed from: m, reason: collision with root package name */
    public DataSetObserver f286096m;

    /* renamed from: n, reason: collision with root package name */
    public e f286097n;

    public c(Context context, Cursor cursor, boolean z16) {
        int i16 = z16 ? 1 : 2;
        if ((i16 & 1) == 1) {
            i16 |= 2;
            this.f286091e = true;
        } else {
            this.f286091e = false;
        }
        boolean z17 = cursor != null;
        this.f286092f = cursor;
        this.f286090d = z17;
        this.f286093g = context;
        this.f286094h = z17 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i16 & 2) == 2) {
            this.f286095i = new a(this);
            this.f286096m = new b(this);
        } else {
            this.f286095i = null;
            this.f286096m = null;
        }
        if (z17) {
            a aVar = this.f286095i;
            if (aVar != null) {
                cursor.registerContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.f286096m;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract void a(View view, Context context, Cursor cursor);

    public void c(Cursor cursor) {
        Cursor cursor2 = this.f286092f;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                a aVar = this.f286095i;
                if (aVar != null) {
                    cursor2.unregisterContentObserver(aVar);
                }
                DataSetObserver dataSetObserver = this.f286096m;
                if (dataSetObserver != null) {
                    cursor2.unregisterDataSetObserver(dataSetObserver);
                }
            }
            this.f286092f = cursor;
            if (cursor != null) {
                a aVar2 = this.f286095i;
                if (aVar2 != null) {
                    cursor.registerContentObserver(aVar2);
                }
                DataSetObserver dataSetObserver2 = this.f286096m;
                if (dataSetObserver2 != null) {
                    cursor.registerDataSetObserver(dataSetObserver2);
                }
                this.f286094h = cursor.getColumnIndexOrThrow("_id");
                this.f286090d = true;
                notifyDataSetChanged();
            } else {
                this.f286094h = -1;
                this.f286090d = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract CharSequence d(Cursor cursor);

    public abstract View f(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f286090d || (cursor = this.f286092f) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i16, View view, ViewGroup viewGroup) {
        if (!this.f286090d) {
            return null;
        }
        this.f286092f.moveToPosition(i16);
        if (view == null) {
            f fVar = (f) this;
            view = fVar.f286101q.inflate(fVar.f286100p, viewGroup, false);
        }
        a(view, this.f286093g, this.f286092f);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f286097n == null) {
            this.f286097n = new e(this);
        }
        return this.f286097n;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        Cursor cursor;
        if (!this.f286090d || (cursor = this.f286092f) == null) {
            return null;
        }
        cursor.moveToPosition(i16);
        return this.f286092f;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        Cursor cursor;
        if (this.f286090d && (cursor = this.f286092f) != null && cursor.moveToPosition(i16)) {
            return this.f286092f.getLong(this.f286094h);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        if (!this.f286090d) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.f286092f.moveToPosition(i16)) {
            throw new IllegalStateException("couldn't move cursor to position " + i16);
        }
        if (view == null) {
            view = f(this.f286093g, this.f286092f, viewGroup);
        }
        a(view, this.f286093g, this.f286092f);
        return view;
    }
}
