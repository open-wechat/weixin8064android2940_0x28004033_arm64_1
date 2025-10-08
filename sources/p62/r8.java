package p62;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderLiveTagConstract;
import com.tencent.mm.ui.MMActivity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.k52;

/* loaded from: classes6.dex */
public final class r8 extends wd2.w4 {

    /* renamed from: d, reason: collision with root package name */
    public FinderLiveTagConstract.Presenter f325105d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r8(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.f45066b04;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        FinderLiveTagConstract.ViewCallback viewCallback;
        FinderLiveTagConstract.Presenter presenter = this.f325105d;
        if (presenter == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        if (i17 == -1 && i16 == 1 && (viewCallback = presenter.f115868h) != null) {
            viewCallback.a();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        B3();
        boolean booleanExtra = getIntent().getBooleanExtra("KEY_HAS_NEXT_ACTION", false);
        ArrayList arrayList = new ArrayList();
        Serializable serializableExtra = getIntent().getSerializableExtra("KEY_TAG_INFO");
        List<byte[]> list = serializableExtra instanceof List ? (List) serializableExtra : null;
        if (list != null) {
            for (byte[] bArr : list) {
                k52 k52Var = new k52();
                k52Var.parseFrom(bArr);
                arrayList.add(k52Var);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new sf2.r2((k52) it.next()));
        }
        this.f325105d = new FinderLiveTagConstract.Presenter(arrayList2, booleanExtra);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity;
        FinderLiveTagConstract.Presenter presenter = this.f325105d;
        if (presenter == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        FinderLiveTagConstract.ViewCallback viewCallback = new FinderLiveTagConstract.ViewCallback(mMActivity, presenter);
        FinderLiveTagConstract.Presenter presenter2 = this.f325105d;
        if (presenter2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        presenter2.c(viewCallback);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        FinderLiveTagConstract.Presenter presenter = this.f325105d;
        if (presenter == null || presenter != null) {
            return;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }
}
