package st2;

import com.tencent.mm.plugin.gallery.view.AlbumScrollBarContainer;
import oh5.f0;

/* loaded from: classes7.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlbumScrollBarContainer f358944d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f358945e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f358946f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(AlbumScrollBarContainer albumScrollBarContainer, float f16, float f17) {
        super(1);
        this.f358944d = albumScrollBarContainer;
        this.f358945e = f16;
        this.f358946f = f17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f358944d.setTranslationY(this.f358945e + (((Number) obj).floatValue() * this.f358946f));
        return f0.f319900a;
    }
}
