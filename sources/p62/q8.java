package p62;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderLiveSubTagConstract;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.k52;

/* loaded from: classes6.dex */
public final class q8 extends wd2.w4 {

    /* renamed from: d, reason: collision with root package name */
    public FinderLiveSubTagConstract.Presenter f325089d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.f45061b01;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        B3();
        boolean booleanExtra = getIntent().getBooleanExtra("KEY_HAS_NEXT_ACTION", false);
        k52 k52Var = new k52();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("KEY_TAG_INFO");
        if (byteArrayExtra == null) {
            k52Var = null;
        } else {
            try {
                k52Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        LinkedList list = k52Var != null ? k52Var.getList(2) : null;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new sf2.r2((k52) it.next()));
            }
        }
        this.f325089d = new FinderLiveSubTagConstract.Presenter(k52Var, arrayList, booleanExtra);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity;
        FinderLiveSubTagConstract.Presenter presenter = this.f325089d;
        if (presenter == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        FinderLiveSubTagConstract.ViewCallback viewCallback = new FinderLiveSubTagConstract.ViewCallback(mMActivity, presenter);
        FinderLiveSubTagConstract.Presenter presenter2 = this.f325089d;
        if (presenter2 != null) {
            presenter2.c(viewCallback);
        } else {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        FinderLiveSubTagConstract.Presenter presenter = this.f325089d;
        if (presenter == null || presenter != null) {
            return;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }
}
