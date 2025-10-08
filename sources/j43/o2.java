package j43;

import android.view.View;
import com.tencent.mm.plugin.masssend.ui.MassSendSelectPreviewFinderActivity;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class o2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MassSendSelectPreviewFinderActivity f276739d;

    public o2(MassSendSelectPreviewFinderActivity massSendSelectPreviewFinderActivity) {
        this.f276739d = massSendSelectPreviewFinderActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/masssend/ui/MassSendSelectPreviewFinderActivity$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MassSendSelectPreviewFinderActivity massSendSelectPreviewFinderActivity = this.f276739d;
        massSendSelectPreviewFinderActivity.setResult(-1);
        massSendSelectPreviewFinderActivity.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/masssend/ui/MassSendSelectPreviewFinderActivity$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
