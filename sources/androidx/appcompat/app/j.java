package androidx.appcompat.app;

import android.content.Context;
import android.widget.ArrayAdapter;

/* loaded from: classes12.dex */
public class j extends ArrayAdapter {
    public j(Context context, int i16, int i17, CharSequence[] charSequenceArr) {
        super(context, i16, i17, charSequenceArr);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }
}
