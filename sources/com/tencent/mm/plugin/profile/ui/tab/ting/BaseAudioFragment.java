package com.tencent.mm.plugin.profile.ui.tab.ting;

import com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment;
import com.tencent.mm.plugin.profile.ui.tab.data.BizProfileDataFetcher;
import hg3.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mg3.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/tab/ting/BaseAudioFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "mg3/a", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public abstract class BaseAudioFragment extends HellAndroidXFragment {

    /* renamed from: h, reason: collision with root package name */
    public static final a f145335h = new a(null);

    /* renamed from: d, reason: collision with root package name */
    public String f145336d;

    /* renamed from: e, reason: collision with root package name */
    public String f145337e;

    /* renamed from: f, reason: collision with root package name */
    public BizProfileDataFetcher f145338f;

    /* renamed from: g, reason: collision with root package name */
    public i f145339g;

    public final i N() {
        i iVar = this.f145339g;
        if (iVar != null) {
            return iVar;
        }
        o.o("tingData");
        throw null;
    }
}
