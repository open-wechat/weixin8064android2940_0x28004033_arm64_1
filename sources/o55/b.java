package o55;

import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.ui.kk;
import java.util.ArrayList;
import java.util.Iterator;
import tw4.h4;

/* loaded from: classes4.dex */
public class b implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View.OnCreateContextMenuListener f316703d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f316704e;

    public b(r rVar, View.OnCreateContextMenuListener onCreateContextMenuListener) {
        this.f316704e = rVar;
        this.f316703d = onCreateContextMenuListener;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        r rVar = this.f316704e;
        rVar.f316752z.clear();
        kk.e("MicroMsg.MMPopupMenu", "registerForPopupMenu AbsListView long click", new Object[0]);
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = new AdapterView.AdapterContextMenuInfo(view, i16, j16);
        this.f316703d.onCreateContextMenu(rVar.f316752z, view, adapterContextMenuInfo);
        Iterator it = ((ArrayList) rVar.f316752z.f367632d).iterator();
        while (it.hasNext()) {
            ((h4) ((MenuItem) it.next())).f367668x = adapterContextMenuInfo;
        }
        rVar.m();
        return true;
    }
}
