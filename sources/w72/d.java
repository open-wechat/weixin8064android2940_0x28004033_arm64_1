package w72;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.r2;
import com.tencent.mm.plugin.finder.feed.ui.to;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.ui.widget.MMNeat7extView;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class d extends b {

    /* renamed from: b, reason: collision with root package name */
    public final String f389529b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f389529b = "LiveExpNineteenItem";
    }

    @Override // w72.b
    public Object a(View view, Continuation continuation) throws Exception {
        CharSequence descriptionSpan;
        FinderItem feedObject;
        CharSequence descriptionSpan2;
        FinderItem feedObject2;
        view.setOnClickListener(new c(this));
        MMNeat7extView mMNeat7extView = (MMNeat7extView) view.findViewById(R.id.su7);
        if (mMNeat7extView == null) {
            return Boolean.FALSE;
        }
        boolean z16 = true;
        mMNeat7extView.setMaxLines(1);
        u42.g gVar = this.f389527a;
        BaseFinderFeed baseFinderFeed = gVar.f369889h;
        CharSequence charSequence = "";
        if (baseFinderFeed == null || (feedObject2 = baseFinderFeed.getFeedObject()) == null || (descriptionSpan = feedObject2.getDescriptionSpan()) == null) {
            descriptionSpan = "";
        }
        to toVarB = r2.f104677a.b(mMNeat7extView.getContext(), gVar.f369889h);
        if ((descriptionSpan.length() == 0) && toVarB == null) {
            mMNeat7extView.setVisibility(8);
            z16 = false;
        } else {
            BaseFinderFeed baseFinderFeed2 = gVar.f369889h;
            if (baseFinderFeed2 != null && (feedObject = baseFinderFeed2.getFeedObject()) != null && (descriptionSpan2 = feedObject.getDescriptionSpan()) != null) {
                charSequence = descriptionSpan2;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            if (toVarB != null) {
                spannableStringBuilder.insert(0, (CharSequence) " ");
                spannableStringBuilder.setSpan(toVarB, 0, 1, 17);
            }
            mMNeat7extView.b(new SpannableString(spannableStringBuilder));
            mMNeat7extView.setVisibility(0);
        }
        return Boolean.valueOf(z16);
    }

    @Override // w72.b
    public int c() {
        return R.layout.e4d;
    }

    @Override // w72.b
    public int e() {
        return 1;
    }

    @Override // w72.b
    public String f() {
        FinderItem feedObject;
        SpannableString descriptionSpan;
        BaseFinderFeed baseFinderFeed = this.f389527a.f369889h;
        String string = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (descriptionSpan = feedObject.getDescriptionSpan()) == null) ? null : descriptionSpan.toString();
        return string == null ? "" : string;
    }

    @Override // w72.b
    public String g() {
        return this.f389529b;
    }
}
