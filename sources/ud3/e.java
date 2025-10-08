package ud3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.order.model.MallTransactionObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.z1;
import java.util.LinkedList;
import tw4.e1;

/* loaded from: classes10.dex */
public class e extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MallTransactionObject f372422d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f372423e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(MallTransactionObject mallTransactionObject, Context context) {
        super(false);
        this.f372422d = mallTransactionObject;
        this.f372423e = context;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        MallTransactionObject mallTransactionObject = this.f372422d;
        boolean zK0 = x8.K0(mallTransactionObject.C);
        Context context = this.f372423e;
        if (!zK0) {
            linkedList2.add(0);
            linkedList.add(context.getString(R.string.f49320kt3));
        }
        if (!x8.K0(mallTransactionObject.D)) {
            linkedList2.add(1);
            linkedList.add(context.getString(R.string.f49321kt4));
        }
        if (!x8.K0(mallTransactionObject.N)) {
            linkedList2.add(2);
            linkedList.add(context.getString(R.string.kt6));
        }
        if (linkedList2.size() == 1) {
            g.b(((Integer) linkedList2.get(0)).intValue(), context, mallTransactionObject);
        } else {
            e1.d(this.f372423e, null, linkedList, linkedList2, null, true, new d(this));
        }
    }
}
