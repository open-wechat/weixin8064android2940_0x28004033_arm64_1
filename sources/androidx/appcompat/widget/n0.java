package androidx.appcompat.widget;

import android.content.res.Resources;
import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;

/* loaded from: classes10.dex */
public class n0 implements ListAdapter, SpinnerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final SpinnerAdapter f5515d;

    /* renamed from: e, reason: collision with root package name */
    public final ListAdapter f5516e;

    public n0(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
        this.f5515d = spinnerAdapter;
        if (spinnerAdapter instanceof ListAdapter) {
            this.f5516e = (ListAdapter) spinnerAdapter;
        }
        if (theme == null || !(spinnerAdapter instanceof ThemedSpinnerAdapter)) {
            return;
        }
        ThemedSpinnerAdapter themedSpinnerAdapter = (ThemedSpinnerAdapter) spinnerAdapter;
        if (themedSpinnerAdapter.getDropDownViewTheme() != theme) {
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }

    @Override // android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        ListAdapter listAdapter = this.f5516e;
        if (listAdapter != null) {
            return listAdapter.areAllItemsEnabled();
        }
        return true;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        SpinnerAdapter spinnerAdapter = this.f5515d;
        if (spinnerAdapter == null) {
            return 0;
        }
        return spinnerAdapter.getCount();
    }

    @Override // android.widget.SpinnerAdapter
    public View getDropDownView(int i16, View view, ViewGroup viewGroup) {
        SpinnerAdapter spinnerAdapter = this.f5515d;
        if (spinnerAdapter == null) {
            return null;
        }
        return spinnerAdapter.getDropDownView(i16, view, viewGroup);
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        SpinnerAdapter spinnerAdapter = this.f5515d;
        if (spinnerAdapter == null) {
            return null;
        }
        return spinnerAdapter.getItem(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        SpinnerAdapter spinnerAdapter = this.f5515d;
        if (spinnerAdapter == null) {
            return -1L;
        }
        return spinnerAdapter.getItemId(i16);
    }

    @Override // android.widget.Adapter
    public int getItemViewType(int i16) {
        return 0;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        return getDropDownView(i16, view, viewGroup);
    }

    @Override // android.widget.Adapter
    public int getViewTypeCount() {
        return 1;
    }

    @Override // android.widget.Adapter
    public boolean hasStableIds() {
        SpinnerAdapter spinnerAdapter = this.f5515d;
        return spinnerAdapter != null && spinnerAdapter.hasStableIds();
    }

    @Override // android.widget.Adapter
    public boolean isEmpty() {
        return getCount() == 0;
    }

    @Override // android.widget.ListAdapter
    public boolean isEnabled(int i16) {
        ListAdapter listAdapter = this.f5516e;
        if (listAdapter != null) {
            return listAdapter.isEnabled(i16);
        }
        return true;
    }

    @Override // android.widget.Adapter
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        SpinnerAdapter spinnerAdapter = this.f5515d;
        if (spinnerAdapter != null) {
            spinnerAdapter.registerDataSetObserver(dataSetObserver);
        }
    }

    @Override // android.widget.Adapter
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        SpinnerAdapter spinnerAdapter = this.f5515d;
        if (spinnerAdapter != null) {
            spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
        }
    }
}
