package x02;

import android.content.DialogInterface;
import com.tencent.mm.plugin.fav.ui.ob;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class m implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f419170d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f419171e;

    public m(r rVar, ArrayList arrayList) {
        this.f419170d = rVar;
        this.f419171e = arrayList;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        ob.h(this.f419170d.getContext(), 4106, this.f419171e);
    }
}
