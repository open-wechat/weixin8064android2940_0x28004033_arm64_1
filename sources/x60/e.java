package x60;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.model.b3;
import com.tencent.mm.pluginsdk.model.c2;
import com.tencent.mm.pluginsdk.model.d2;
import com.tencent.mm.pluginsdk.model.l0;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class e implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d2 f420914a;

    public e(d2 d2Var) {
        this.f420914a = d2Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.l0
    public void a(Context context) {
        b3 b3Var;
        o.g(context, "context");
        c2 c2Var = this.f420914a.f178987j;
        if (c2Var == null || (b3Var = c2Var.f178966b) == null) {
            return;
        }
        qx4.c cVar = ((px4.b) b3Var).f331796a;
        Context context2 = cVar.f340879a;
        Object systemService = context2.getSystemService("clipboard");
        o.e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager clipboardManager = (ClipboardManager) systemService;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = cVar.a().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str != null) {
                arrayList.add(new ClipData.Item(str));
                arrayList2.add("text/plain");
            }
        }
        Iterator it5 = ((ArrayList) cVar.d()).iterator();
        while (it5.hasNext()) {
            qx4.a aVar = (qx4.a) it5.next();
            Uri uri = aVar.f340874a;
            if (uri == null) {
                o.o("uri");
                throw null;
            }
            arrayList.add(new ClipData.Item(uri));
            String str2 = aVar.f340875b;
            if (str2 == null) {
                str2 = "application/octet-stream";
            }
            arrayList2.add(str2);
        }
        if (arrayList.isEmpty()) {
            int i16 = c4.f198366n;
            b4 b4Var = new b4(context2);
            b4Var.d(R.string.o7u);
            b4Var.c();
            return;
        }
        ClipData clipData = new ClipData(new ClipDescription(cVar.f340889k, (String[]) arrayList2.toArray(new String[0])), (ClipData.Item) arrayList.get(0));
        int i17 = 1;
        int size = arrayList.size() - 1;
        if (1 <= size) {
            while (true) {
                clipData.addItem((ClipData.Item) arrayList.get(i17));
                if (i17 == size) {
                    break;
                } else {
                    i17++;
                }
            }
        }
        clipboardManager.setPrimaryClip(clipData);
        int i18 = c4.f198366n;
        b4 b4Var2 = new b4(context2);
        b4Var2.d(R.string.o7v);
        b4Var2.b(R.raw.check_mark_regular);
        b4Var2.c();
    }
}
