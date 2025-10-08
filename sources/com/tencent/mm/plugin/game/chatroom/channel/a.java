package com.tencent.mm.plugin.game.chatroom.channel;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.h2;
import androidx.fragment.app.i2;
import androidx.fragment.app.y1;
import com.tencent.mm.plugin.game.autogen.chatroom.Channel;
import du2.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public class a extends y1 implements l {

    /* renamed from: i, reason: collision with root package name */
    public final FragmentManager f130336i;

    /* renamed from: m, reason: collision with root package name */
    public final List f130337m;

    public a(FragmentManager fragmentManager) {
        super(fragmentManager, 0);
        this.f130337m = new ArrayList();
        this.f130336i = fragmentManager;
    }

    @Override // du2.l
    public void I(int i16) {
        Iterator it = ((ArrayList) this.f130337m).iterator();
        while (it.hasNext()) {
            ((ChatChannelFragment) it.next()).I(i16);
        }
    }

    public ChatChannelFragment b(int i16) {
        Iterator it = ((ArrayList) this.f130337m).iterator();
        while (it.hasNext()) {
            ChatChannelFragment chatChannelFragment = (ChatChannelFragment) it.next();
            Channel channel = chatChannelFragment.f130303g;
            if (channel != null && channel.channel_id == i16) {
                return chatChannelFragment;
            }
        }
        return null;
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return ((ArrayList) this.f130337m).size();
    }

    @Override // androidx.fragment.app.y1
    public Fragment getItem(int i16) {
        List list = this.f130337m;
        return (Fragment) ((ArrayList) list).get(i16 % ((ArrayList) list).size());
    }

    @Override // androidx.viewpager.widget.a
    public int getItemPosition(Object obj) {
        return -2;
    }

    @Override // androidx.fragment.app.y1, androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup viewGroup, int i16) {
        ChatChannelFragment chatChannelFragment = (ChatChannelFragment) super.instantiateItem(viewGroup, i16);
        String tag = chatChannelFragment.getTag();
        if (chatChannelFragment == getItem(i16)) {
            return chatChannelFragment;
        }
        i2 i2VarBeginTransaction = this.f130336i.beginTransaction();
        i2VarBeginTransaction.j(chatChannelFragment);
        ChatChannelFragment chatChannelFragment2 = (ChatChannelFragment) getItem(i16);
        i2VarBeginTransaction.h(viewGroup.getId(), chatChannelFragment2, tag, 1);
        i2VarBeginTransaction.b(new h2(7, chatChannelFragment2));
        i2VarBeginTransaction.e();
        return chatChannelFragment2;
    }

    @Override // du2.l
    public void z(Map map) {
        Iterator it = ((ArrayList) this.f130337m).iterator();
        while (it.hasNext()) {
            ((ChatChannelFragment) it.next()).z(map);
        }
    }
}
