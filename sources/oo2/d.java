package oo2;

import android.widget.TextView;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;

/* loaded from: classes4.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f f321182d;

    /* renamed from: e */
    public final /* synthetic */ FinderObject f321183e;

    public d(f fVar, FinderObject finderObject) {
        this.f321182d = fVar;
        this.f321183e = finderObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.f321182d;
        TextView textView = fVar.f321190c;
        fVar.getClass();
        FinderObjectDesc objectDesc = this.f321183e.getObjectDesc();
        String description = objectDesc != null ? objectDesc.getDescription() : null;
        if (description == null) {
            description = "";
        }
        textView.setText(description);
    }
}
