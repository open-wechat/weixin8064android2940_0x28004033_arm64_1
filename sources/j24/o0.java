package j24;

import android.content.Context;
import android.widget.CompoundButton;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StoryCheckedFavFromGalleryEvent;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276368d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f276369e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(StoryGalleryView storyGalleryView, Context context) {
        super(2);
        this.f276368d = storyGalleryView;
        this.f276369e = context;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        CompoundButton checkBox = (CompoundButton) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        kotlin.jvm.internal.o.g(checkBox, "checkBox");
        StoryGalleryView storyGalleryView = this.f276368d;
        int size = storyGalleryView.f162215z.size();
        int i16 = storyGalleryView.f162208u;
        if (i16 >= 0 && i16 < size) {
            ArrayList arrayList = storyGalleryView.f162215z;
            int size2 = ((ArrayList) arrayList.get(i16)).size();
            int i17 = storyGalleryView.f162209v;
            if (i17 >= 0 && i17 < size2) {
                Object obj3 = ((ArrayList) arrayList.get(storyGalleryView.f162208u)).get(storyGalleryView.f162209v);
                kotlin.jvm.internal.o.f(obj3, "get(...)");
                long j16 = ((z14.f) obj3).f441065a.field_storyID;
                int i18 = StoryGalleryView.f162191l1;
                m2.j("MicroMsg.StoryGalleryView", "onCheckedFav " + j16 + ' ' + zBooleanValue, null);
                if (!zBooleanValue) {
                    storyGalleryView.getCheckedFavList().remove(Long.valueOf(j16));
                } else if (storyGalleryView.getCheckedFavList().size() >= 9) {
                    checkBox.setChecked(false);
                    Context context = this.f276369e;
                    tw4.e1.r(context, "", context.getResources().getString(R.string.jmi));
                } else if (!storyGalleryView.getCheckedFavList().contains(Long.valueOf(j16))) {
                    storyGalleryView.getCheckedFavList().add(Long.valueOf(j16));
                }
                StoryCheckedFavFromGalleryEvent storyCheckedFavFromGalleryEvent = new StoryCheckedFavFromGalleryEvent();
                storyCheckedFavFromGalleryEvent.f52211g.getClass();
                storyCheckedFavFromGalleryEvent.e();
            }
        }
        return oh5.f0.f319900a;
    }
}
