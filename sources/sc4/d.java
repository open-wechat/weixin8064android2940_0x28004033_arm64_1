package sc4;

import com.tencent.mm.autogen.events.VideoBackgroundRemuxResultEventEvent;
import di5.l;
import dl.k00;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes4.dex */
public final class d extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f354781d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str) {
        super(1);
        this.f354781d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        VideoBackgroundRemuxResultEventEvent videoBackgroundRemuxResultEventEvent = new VideoBackgroundRemuxResultEventEvent();
        k00 k00Var = videoBackgroundRemuxResultEventEvent.f52273g;
        k00Var.f213368a = 4001;
        k00Var.f213369b = this.f354781d;
        k00Var.f213371d = iIntValue;
        k00Var.f213370c = -1;
        videoBackgroundRemuxResultEventEvent.e();
        return f0.f319900a;
    }
}
