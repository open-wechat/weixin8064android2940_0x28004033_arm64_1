package k4;

import android.database.Cursor;
import android.widget.Filter;
import androidx.appcompat.widget.k2;

/* loaded from: classes12.dex */
public class e extends Filter {

    /* renamed from: a */
    public final d f286098a;

    public e(d dVar) {
        this.f286098a = dVar;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return ((k2) this.f286098a).d((Cursor) obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x002e  */
    @Override // android.widget.Filter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r5) {
        /*
            r4 = this;
            k4.d r0 = r4.f286098a
            androidx.appcompat.widget.k2 r0 = (androidx.appcompat.widget.k2) r0
            if (r5 != 0) goto L9
            java.lang.String r5 = ""
            goto L10
        L9:
            r0.getClass()
            java.lang.String r5 = r5.toString()
        L10:
            androidx.appcompat.widget.SearchView r1 = r0.f5487r
            int r2 = r1.getVisibility()
            r3 = 0
            if (r2 != 0) goto L2e
            int r1 = r1.getWindowVisibility()
            if (r1 == 0) goto L20
            goto L2e
        L20:
            android.app.SearchableInfo r1 = r0.f5488s     // Catch: java.lang.RuntimeException -> L2e
            r2 = 50
            android.database.Cursor r5 = r0.j(r1, r5, r2)     // Catch: java.lang.RuntimeException -> L2e
            if (r5 == 0) goto L2e
            r5.getCount()     // Catch: java.lang.RuntimeException -> L2e
            goto L2f
        L2e:
            r5 = r3
        L2f:
            android.widget.Filter$FilterResults r0 = new android.widget.Filter$FilterResults
            r0.<init>()
            if (r5 == 0) goto L3f
            int r1 = r5.getCount()
            r0.count = r1
            r0.values = r5
            goto L44
        L3f:
            r5 = 0
            r0.count = r5
            r0.values = r3
        L44:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k4.e.performFiltering(java.lang.CharSequence):android.widget.Filter$FilterResults");
    }

    @Override // android.widget.Filter
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        d dVar = this.f286098a;
        Cursor cursor = ((c) dVar).f286092f;
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        ((k2) dVar).c((Cursor) obj);
    }
}
