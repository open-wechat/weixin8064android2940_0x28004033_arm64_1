package eg;

import android.content.Context;
import android.view.OrientationEventListener;
import android.view.WindowManager;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class a extends OrientationEventListener {

    /* renamed from: a */
    public final /* synthetic */ WindowManager f221176a;

    /* renamed from: b */
    public final /* synthetic */ c f221177b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, Context context, WindowManager windowManager) {
        super(context);
        this.f221177b = cVar;
        this.f221176a = windowManager;
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i16) {
        int rotation = this.f221176a.getDefaultDisplay().getRotation();
        c cVar = this.f221177b;
        if (cVar.f221179b == rotation) {
            return;
        }
        Iterator it = cVar.f221181d.iterator();
        while (it.hasNext()) {
            ((b) it.next()).onDisplayOrientationChanged(rotation);
        }
        cVar.f221179b = rotation;
    }
}
