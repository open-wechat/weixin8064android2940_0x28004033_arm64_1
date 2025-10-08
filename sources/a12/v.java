package a12;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.c5;
import com.tencent.mm.plugin.fav.ui.widget.FavSearchActionView;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f539d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f540e;

    public v(w wVar, View view) {
        this.f540e = wVar;
        this.f539d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        x xVar = this.f540e.f542d.N;
        String string = ((TextView) this.f539d).getText().toString();
        FavSearchActionView favSearchActionView = ((o) xVar).f486d;
        favSearchActionView.f95866e.getClass();
        favSearchActionView.c(favSearchActionView.f95866e.getEditText());
        List list = favSearchActionView.f95867f;
        Context context = favSearchActionView.getContext();
        int i16 = -1;
        if (context != null) {
            if (context.getString(R.string.cd9).equals(string)) {
                i16 = 21;
            } else if (context.getString(R.string.cdf).equals(string)) {
                i16 = 5;
            } else if (context.getString(R.string.f47152cd1).equals(string)) {
                i16 = 8;
            } else if (context.getString(R.string.cda).equals(string)) {
                i16 = 7;
            } else if (context.getString(R.string.cde).equals(string)) {
                i16 = 17;
            } else if (context.getString(R.string.cdh).equals(string)) {
                i16 = 3;
            } else if (context.getString(R.string.cdc).equals(string)) {
                i16 = 18;
            } else if (context.getString(R.string.cd_).equals(string)) {
                i16 = 6;
            }
        }
        ((LinkedList) list).remove(i16);
        favSearchActionView.b();
        q qVar = favSearchActionView.f95870i;
        if (qVar == null) {
            return;
        }
        ((c5) qVar).a(list, favSearchActionView.f95869h, favSearchActionView.f95868g, true);
    }
}
