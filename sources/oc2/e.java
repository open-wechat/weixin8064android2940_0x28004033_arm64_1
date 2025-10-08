package oc2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.live.viewmodel.w7;
import d05.z;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f317840d;

    public e(f fVar) {
        this.f317840d = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/FinderLiveGuideAnchorWriteTopicPanel$openPanel$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f fVar = this.f317840d;
        fVar.a();
        Context context = fVar.f111732d;
        o.g(context, "context");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((w7) zVar.a((AppCompatActivity) context).a(w7.class)).Q3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/FinderLiveGuideAnchorWriteTopicPanel$openPanel$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
