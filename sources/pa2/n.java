package pa2;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.live.mic.pk.factory.FinderLiveVisitorLinkConvertFactory;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class n extends j {

    /* renamed from: o */
    public final n92.e f326162o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(View root, tb2.e liveData, n92.e userInterface) {
        super(root, liveData);
        o.g(root, "root");
        o.g(liveData, "liveData");
        o.g(userInterface, "userInterface");
        this.f326162o = userInterface;
        this.f326155n = new m92.k(new FinderLiveVisitorLinkConvertFactory(liveData, new l(this, liveData, root)), this.f326154m);
        RecyclerView recyclerView = this.f326152k;
        if (recyclerView == null) {
            return;
        }
        recyclerView.setAdapter(a());
    }
}
